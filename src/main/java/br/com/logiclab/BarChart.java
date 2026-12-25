package br.com.logiclab;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;

final class BarChart extends JPanel {
    private static final long serialVersionUID = 1L;
    private transient int[] values = new int[0];
    BarChart() { setPreferredSize(new Dimension(500,180)); }
    void setValues(int[] data) { values = data.clone(); repaint(); }
    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (values == null || values.length == 0) return;
        int axis = getHeight()/2, max = 1;
        for (int value : values) max = Math.max(max, Math.abs(value));
        int width = Math.max(1,(getWidth()-20)/values.length);
        g.setColor(getForeground()); g.drawLine(10,axis,getWidth()-10,axis);
        for (int i=0;i<values.length;i++) {
            int v=values[i], h=Math.max(2,Math.abs(v)*Math.max(1,axis-24)/max), x=10+i*width;
            g.setColor(v<0 ? new Color(234,88,12) : new Color(37,99,235));
            g.fillRect(x,v<0?axis:axis-h,Math.max(1,width-4),h);
            g.setColor(getForeground()); g.drawString(Integer.toString(v),x,v<0?axis+h+13:axis-h-4);
        }
    }
}
