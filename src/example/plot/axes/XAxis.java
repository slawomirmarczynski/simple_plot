package example.plot.axes;

import example.plot.SimplePlot;

import java.awt.*;

public class XAxis extends Axis {
    public XAxis(SimplePlot simplePlot) {
        super(simplePlot);
    }

    int f(double value) {
        return (int) ((value - min) / (max - min) * (width - x0) + x0);
    }

    @Override
    public void draw(Graphics graphics) {
        super.draw(graphics);

        Graphics2D g = (Graphics2D) graphics;

        Color oldColor = g.getColor();
        Stroke oldStroke = g.getStroke();
        Font oldFont = g.getFont();

        g.setStroke(axisStroke);
        g.setColor(axisColor);
        g.drawLine(x0, height - y0, width, height - y0);
        for(double x = min; x < max + minorTickStep; x += minorTickStep) {
            int xPos = f(x);
            g.drawLine(xPos, height - y0, xPos, height - y0 + minorGridLength);
        }
        for(double x = min; x < max + majorTickStep; x += majorTickStep) {
            int xPos = f(x);
            g.drawLine(xPos, height - y0, xPos, height - y0 + majorGridLength);
        }

        if (isMinorGrid) {
            g.setStroke(minorGridStroke);
            g.setColor(minorGridColor);
            for(double x = min; x < max + minorTickStep; x += minorTickStep) {
                int xPos = f(x);
                g.drawLine(xPos, 0, xPos, height - y0);
            }
            g.setColor(Color.BLACK);
        }

        if (isMajorGrid) {
            g.setStroke(majorGridStroke);
            g.setColor(majorGridColor);
            for(double x = min; x < max + majorTickStep; x += majorTickStep) {
                int xPos = f(x);
                g.drawLine(xPos, 0, xPos, height - y0);
            }
        }

        g.setColor(axisColor);
        g.setStroke(axisStroke);
        g.setFont(font);

        String s = "X Axis ...............!!!!!!!!";
        int x = width / 2;
        int y = height / 2;

        x = x - fontMetrics.stringWidth(s) / 2;
        y = y + fontMetrics.getHeight() / 2;

        g.drawString(s, x, y);

        g.setStroke(oldStroke);
        g.setColor(oldColor);
        g.setFont(oldFont);
    }
}
