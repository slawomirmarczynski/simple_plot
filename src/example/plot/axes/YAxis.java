package example.plot.axes;

import example.plot.SimplePlot;

import java.awt.*;

public class YAxis extends Axis {
    public YAxis(SimplePlot simplePlot) {
        super(simplePlot);
    }

    int f(double value) {
        return (int) (height - y0 - (value - min) / (max - min) * (height - y0));
    }

    @Override
    public void draw(Graphics graphics) {
        super.draw(graphics);

        Graphics2D g = (Graphics2D) graphics;

        g.setStroke(axisStroke);
        g.setColor(axisColor);
        g.drawLine(x0, 0, x0, height - y0);
        for(double y = min; y < max + minorTickStep; y += minorTickStep) {
            int yPos = f(y);
            g.drawLine(x0, yPos, x0 - 8, yPos);
        }
        for(double y = min; y < max + majorTickStep; y += majorTickStep) {
            int yPos = f(y);
            g.drawLine(x0, yPos, x0 - 15, yPos);
        }


        if (isMinorGrid) {
            g.setStroke(minorGridStroke);
            g.setColor(minorGridColor);
            for(double y = min; y < max + minorTickStep; y += minorTickStep) {
                int yPos = f(y);
                g.drawLine(x0, yPos, width, yPos);
            }
        }

        if (isMajorGrid) {
            g.setStroke(majorGridStroke);
            g.setColor(majorGridColor);
            for(double y = min; y < max + majorTickStep; y += majorTickStep) {
                int yPos = f(y);
                g.drawLine(x0, yPos, width, yPos);
            }
        }
    }
}
