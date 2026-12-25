package br.com.logiclab;

import javax.swing.*;
import java.awt.*;
import br.com.logiclab.application.*;
import br.com.logiclab.adapter.*;

public final class Main {
    private final JFrame frame = new JFrame("LogicLab v0.4.1 | Laboratório computacional");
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
    private final JTextField[] vectors = new JTextField[7], targets = new JTextField[7];
    private final JSlider step = new JSlider(0,0,0);
    private final JTextArea visual = new JTextArea(8,40);
    private final java.util.List<String> snapshots = new java.util.ArrayList<>();
    private final BarChart chart = new BarChart();
    private final javax.swing.Timer animation = new javax.swing.Timer(400, e -> {
        if (step.getValue() < step.getMaximum()) step.setValue(step.getValue()+1);
        else ((javax.swing.Timer)e.getSource()).stop();
    });
    private void showStep() {
        if (snapshots.isEmpty()) { visual.setText(""); chart.setValues(new int[0]); return; }
        String row = snapshots.get(step.getValue());
        StringBuilder text = new StringBuilder("Etapa " + (step.getValue()+1) + " / " + snapshots.size() + "\n");
        if (row.startsWith("Indice:")) text.append(row,0,row.indexOf("Inicio:")).append("\n");
        String[] nums = row.substring(row.indexOf('[')+1,row.indexOf(']')).split(", ");
        int max = 1;
        for (String n : nums) max = Math.max(max,Math.abs(Integer.parseInt(n)));
        for (String n : nums) { int v = Integer.parseInt(n); text.append(String.format("%4d | %s%s%n",v,v<0?"-":"+","█".repeat(Math.abs(v)*24/max))); }
        visual.setText(text.toString());
        chart.setValues(java.util.Arrays.stream(nums).mapToInt(Integer::parseInt).toArray());
    }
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
        JLabel brand=new JLabel("LOGICLAB  /  04"); brand.setFont(new Font(Font.SANS_SERIF,Font.BOLD,18)); sidebar.add(brand);
        sidebar.add(Box.createVerticalStrut(24));
        for (int i = 0; i < LaboratoryRegistry.all().size(); i++) {
            int index = i;
            var lab = LaboratoryRegistry.all().get(i);
            JButton nav = new JButton(String.format("%02d  %s", i + 1, lab.title()));
            nav.setAlignmentX(Component.LEFT_ALIGNMENT);
            nav.setMaximumSize(new Dimension(220,42));
            nav.addActionListener(e -> tabs.setSelectedIndex(index));
            sidebar.add(nav);
            sidebar.add(Box.createVerticalStrut(8));
        }
        sidebar.add(Box.createVerticalGlue()); sidebar.add(new JLabel("Java 21  |  Python")); frame.add(sidebar,BorderLayout.WEST);
        tabs.addTab("Lógica booleana",panel(new JLabel("Operador:"),op,a,b));
        from.setSelectedItem(10); to.setSelectedItem(2);
        tabs.addTab("Sistemas numéricos",panel(new JLabel("Valor:"),value,new JLabel("De:"),from,new JLabel("Para:"),to));
        tabs.addTab("Variáveis",panel(new JLabel("A:"),va,new JLabel("B:"),vb,new JLabel("Soma e produto")));
        tabs.addTab("Condicionais",panel(new JLabel("A:"),ca,new JLabel("B:"),cb,new JLabel("Comparar A e B")));
        tabs.addTab("Repetições",panel(new JLabel("N (0–100):"),count,new JLabel("Somar de 1 até N")));
        for (int i=0;i<7;i++) {
            vectors[i]=new JTextField(i==4?"11, 12, 22, 25, 34, 64, 90":"64, 34, 25, 12, 22, 11, 90",25);
            targets[i]=new JTextField("25",5);
            tabs.addTab(LaboratoryRegistry.all().get(i+5).title(),panel(new JLabel("Vetor:"),vectors[i],new JLabel((i==3||i==4)?"Buscar:":"Alvo (ignorado):"),targets[i]));
        }
        visual.setEditable(false); visual.setFont(new Font(Font.MONOSPACED,Font.PLAIN,13));
        step.addChangeListener(e -> showStep());
        JPanel tracePanel = new JPanel(new BorderLayout()); tracePanel.add(chart, BorderLayout.CENTER);
        JButton play = new JButton("Reproduzir"), pause = new JButton("Pausar"), reset = new JButton("Reiniciar"), random = new JButton("Gerar vetor");
        JSlider speed = new JSlider(50, 1000, 400);
        play.addActionListener(e -> { if (!snapshots.isEmpty()) { if (step.getValue()==step.getMaximum()) step.setValue(0); animation.start(); } });
        pause.addActionListener(e -> animation.stop());
        reset.addActionListener(e -> { animation.stop(); step.setValue(0); });
        speed.addChangeListener(e -> animation.setDelay(1050-speed.getValue()));
        random.addActionListener(e -> {
            int selected = tabs.getSelectedIndex();
            if (selected < 5) return;
            int[] values = java.util.concurrent.ThreadLocalRandom.current().ints(10,-99,100).toArray();
            if (selected == 9) java.util.Arrays.sort(values);
            vectors[selected-5].setText(java.util.Arrays.toString(values).replace("[", "").replace("]", ""));
        });
        JPanel controls = new JPanel(new BorderLayout());
        controls.add(step, BorderLayout.NORTH);
        controls.add(panel(play,pause,reset,random,new JLabel("Velocidade"),speed),BorderLayout.SOUTH);
        tracePanel.add(controls,BorderLayout.SOUTH);
        output.setEditable(false); output.setFont(new Font(Font.MONOSPACED,Font.PLAIN,15));
        JPanel center = new JPanel(new BorderLayout()); center.add(tabs,BorderLayout.NORTH); center.add(new JSplitPane(JSplitPane.VERTICAL_SPLIT,new JScrollPane(output),tracePanel),BorderLayout.CENTER); frame.add(center);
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
        String mode = LaboratoryRegistry.all().get(tab).mode();
        String first = tab>=5?vectors[tab-5].getText():tab==2?va.getText():tab==3?ca.getText():count.getText();
        String second = tab>=5?targets[tab-5].getText():tab==2?vb.getText():tab==3?cb.getText():"0";
        boolean logic = tab==0, usePython = language.getSelectedIndex()==1;
        boolean av=a.isSelected(), bv=b.isSelected(); Engine.Op operator=(Engine.Op)op.getSelectedItem();
        String input=value.getText(), executable=python.getText().strip(); int f=(Integer)from.getSelectedItem(), t=(Integer)to.getSelectedItem();
        animation.stop(); snapshots.clear(); chart.setValues(new int[0]); step.setValue(0); visual.setText(""); run.setEnabled(false); status.setText("Executando..."); output.setText("Executando...");
        new SwingWorker<String,Void>() {
            protected String doInBackground() throws Exception {
                SimulationRequest request = tab >= 2
                        ? new SimulationRequest(mode, java.util.List.of(first, second))
                        : logic ? new SimulationRequest("logic", java.util.List.of(operator.name(), av?"1":"0", bv?"1":"0"))
                        : new SimulationRequest("convert", java.util.List.of(input, Integer.toString(f), Integer.toString(t)));
                String result = new SimulationCommand(new SimulationService(EngineFactory.create(usePython ? EngineFactory.Kind.PYTHON : EngineFactory.Kind.JAVA, executable)), request).execute();
                return tab == 1 ? "Conversão: " + input + " (base " + f + ") → " + result + " (base " + t + ")" : result;
            }
            protected void done() { try {String result=get(); output.setText(result); snapshots.clear(); if(tab>=5) for(String line:result.split("\n")) if(line.startsWith("[") || line.startsWith("Inicio:")) snapshots.add(line); else if(line.startsWith("Indice:") && !snapshots.isEmpty()) snapshots.add(line + " " + snapshots.get(0)); step.setValue(0); step.setMaximum(Math.max(0,snapshots.size()-1)); showStep(); status.setText("Execução concluída");} catch(Exception e){status.setText("Falha na execução"); output.setText("Erro: "+(e.getCause()==null?e.getMessage():e.getCause().getMessage()));} finally {run.setEnabled(true);} }
        }.execute();
    }
    public static void main(String[] args) { SwingUtilities.invokeLater(Main::new); }
}
