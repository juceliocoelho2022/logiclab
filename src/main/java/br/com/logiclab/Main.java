package br.com.logiclab;

import javax.swing.*;
import java.awt.*;
import java.util.concurrent.TimeUnit;

public class Main {
    private final JFrame frame = new JFrame("LogicLab v0.3.0 | Laboratório computacional");
    private final JTextField python = new JTextField("python", 16);
    private final JComboBox<String> language = new JComboBox<>(new String[]{"Java", "Python"});
    private final JTextArea output = new JTextArea(14, 50);
    private final JButton run = new JButton("Executar simulação");
    private final JComboBox<Engine.Op> op = new JComboBox<>(Engine.Op.values());
    private final JCheckBox a = new JCheckBox("A = verdadeiro", true), b = new JCheckBox("B = verdadeiro");
    private final JTextField value = new JTextField("42", 16);
    private final JComboBox<Integer> from = new JComboBox<>(new Integer[]{2,8,10,16}), to = new JComboBox<>(new Integer[]{2,8,10,16});
    private final JTabbedPane tabs = new JTabbedPane();
    private final JComboBox<String> theme = new JComboBox<>(new String[]{"Dark", "Moderate", "Light"});
    private final JLabel status = new JLabel("Pronto para executar");
    private final JLabel heading = new JLabel("Laboratório de lógica computacional");
    private final JTextField va = new JTextField("10",8), vb = new JTextField("5",8), ca = new JTextField("10",8), cb = new JTextField("5",8), count = new JTextField("5",8);
    private void applyTheme() {
        int mode=theme.getSelectedIndex();
        Color bg=Color.decode(mode==0?"#111827":mode==1?"#E2E8F0":"#F8FAFC");
        Color surface=Color.decode(mode==0?"#1E293B":mode==1?"#F1F5F9":"#FFFFFF");
        Color fg=Color.decode(mode==0?"#E2E8F0":"#172554");
        recolor(frame.getContentPane(),bg,surface,fg);
        run.setBackground(Color.decode("#2563EB")); run.setForeground(Color.WHITE);
        frame.repaint();
    }
    private static void recolor(Component c, Color bg, Color surface, Color fg) {
        c.setForeground(fg); c.setBackground(c instanceof JTextArea || c instanceof JTextField || c instanceof JComboBox || c instanceof JButton ? surface:bg);
        if(c instanceof Container container) for(Component child:container.getComponents()) recolor(child,bg,surface,fg);
    }
    private static JPanel panel(Component... components) { JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT,12,12)); for(Component c:components) p.add(c); return p; }
    public Main() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10,10));
        JPanel header=new JPanel(new BorderLayout());
        heading.setFont(new Font(Font.SANS_SERIF,Font.BOLD,25));
        heading.setBorder(BorderFactory.createEmptyBorder(18,20,8,20));
        header.add(heading,BorderLayout.NORTH);
        header.add(panel(new JLabel("Motor:"),language,new JLabel("Executável Python:"),python,new JLabel("Tema:"),theme),BorderLayout.SOUTH);
        frame.add(header,BorderLayout.NORTH);
        JPanel sidebar=new JPanel(); sidebar.setLayout(new BoxLayout(sidebar,BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(18,12,18,12));
        JLabel brand=new JLabel("LOGICLAB  /  03"); brand.setFont(new Font(Font.SANS_SERIF,Font.BOLD,18)); sidebar.add(brand);
        sidebar.add(Box.createVerticalStrut(24));
        for(String name:new String[]{"01  Lógica booleana","02  Sistemas numéricos","03  Variáveis","04  Condicionais","05  Repetições"}) {
            int index=Integer.parseInt(name.substring(0,2))-1; JButton nav=new JButton(name); nav.setAlignmentX(Component.LEFT_ALIGNMENT); nav.setMaximumSize(new Dimension(220,42)); nav.addActionListener(e->tabs.setSelectedIndex(index)); sidebar.add(nav); sidebar.add(Box.createVerticalStrut(8));
        }
        sidebar.add(Box.createVerticalGlue()); sidebar.add(new JLabel("Java 21  |  Python")); frame.add(sidebar,BorderLayout.WEST);
        tabs.addTab("Lógica booleana",panel(new JLabel("Operador:"),op,a,b));
        from.setSelectedItem(10); to.setSelectedItem(2);
        tabs.addTab("Sistemas numéricos",panel(new JLabel("Valor:"),value,new JLabel("De:"),from,new JLabel("Para:"),to));
        tabs.addTab("Variáveis",panel(new JLabel("A:"),va,new JLabel("B:"),vb,new JLabel("Soma e produto")));
        tabs.addTab("Condicionais",panel(new JLabel("A:"),ca,new JLabel("B:"),cb,new JLabel("Comparar A e B")));
        tabs.addTab("Repetições",panel(new JLabel("N (0–100):"),count,new JLabel("Somar de 1 até N")));
        output.setEditable(false); output.setFont(new Font(Font.MONOSPACED,Font.PLAIN,15));
        JPanel center = new JPanel(new BorderLayout()); center.add(tabs,BorderLayout.NORTH); center.add(new JScrollPane(output),BorderLayout.CENTER); frame.add(center);
        output.setBorder(BorderFactory.createEmptyBorder(18,18,18,18));
        output.setText("Selecione um laboratório, configure as entradas e execute a simulação.");
        run.setFont(new Font(Font.SANS_SERIF,Font.BOLD,14));
        frame.add(panel(run,status),BorderLayout.SOUTH);
        theme.addActionListener(e->applyTheme()); applyTheme();
        op.addActionListener(e -> b.setEnabled(op.getSelectedItem()!=Engine.Op.NOT));
        run.addActionListener(e -> execute());
        frame.pack(); frame.setMinimumSize(new Dimension(1000,620)); frame.setLocationRelativeTo(null); frame.setVisible(true);
    }
    private void execute() {
        int tab = tabs.getSelectedIndex();
        String mode = tab==2?"variables":tab==3?"condition":"loop";
        String first = tab==2?va.getText():tab==3?ca.getText():count.getText();
        String second = tab==2?vb.getText():tab==3?cb.getText():"0";
        boolean logic = tab==0, usePython = language.getSelectedIndex()==1;
        boolean av=a.isSelected(), bv=b.isSelected(); Engine.Op operator=(Engine.Op)op.getSelectedItem();
        String input=value.getText(), executable=python.getText().strip(); int f=(Integer)from.getSelectedItem(), t=(Integer)to.getSelectedItem();
        run.setEnabled(false); status.setText("Executando..."); output.setText("Executando...");
        new SwingWorker<String,Void>() {
            protected String doInBackground() throws Exception {
                if(tab>=2) return usePython ? callPython(executable,mode,first,second) : Programming.simulate(mode,first,second);
                if(usePython) return logic ? callPython(executable,"logic",operator.name(),av?"1":"0",bv?"1":"0") : callPython(executable,"convert",input,Integer.toString(f),Integer.toString(t));
                if(!logic) return "Conversão: "+input+" (base "+f+") → "+Engine.convert(input,f,t)+" (base "+t+")";
                StringBuilder s=new StringBuilder("Resultado: "+Engine.calculate(av,bv,operator)+"\n\nTabela-verdade: "+operator+"\nA  B  Saída\n");
                for(boolean x:new boolean[]{false,true}) for(boolean y:new boolean[]{false,true}) { if(operator==Engine.Op.NOT && y) continue; s.append(String.format("%d  %s  %d%n",x?1:0,operator==Engine.Op.NOT?"-":y?"1":"0",Engine.calculate(x,y,operator)?1:0)); }
                return s.toString();
            }
            protected void done() { try {output.setText(get()); status.setText("Execução concluída");} catch(Exception e){status.setText("Falha na execução"); output.setText("Erro: "+(e.getCause()==null?e.getMessage():e.getCause().getMessage()));} finally {run.setEnabled(true);} }
        }.execute();
    }
    private static String callPython(String executable,String... args) throws Exception {
        java.util.List<String> cmd=new java.util.ArrayList<>(); cmd.add(executable); cmd.add("python/logic_engine.py"); cmd.addAll(java.util.List.of(args));
        java.nio.file.Path temp=java.nio.file.Files.createTempFile("logiclab-", ".txt");
        try { ProcessBuilder builder=new ProcessBuilder(cmd).redirectErrorStream(true).redirectOutput(temp.toFile()); builder.environment().put("PYTHONIOENCODING","utf-8"); Process p=builder.start();
            if(!p.waitFor(10,TimeUnit.SECONDS)){p.destroyForcibly(); p.waitFor(); throw new IllegalStateException("Tempo limite excedido");}
            String result=java.nio.file.Files.readString(temp); if(p.exitValue()!=0) throw new IllegalArgumentException(result); return result;
        } finally {java.nio.file.Files.deleteIfExists(temp);}
    }
    public static void main(String[] args) { SwingUtilities.invokeLater(Main::new); }
}
