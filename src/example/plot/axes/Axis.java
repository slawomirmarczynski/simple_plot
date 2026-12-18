package example.plot.axes;

import example.plot.SimplePlot;
import example.plot.Values;

import java.awt.*;

public abstract class Axis {

    protected final SimplePlot simplePlot;

    protected int width;
    protected int height;

    protected double min = 0.0;
    protected double max = 10.0;
    protected double majorTickStep = 2.5;
    protected double minorTickStep = 0.5;

    protected final int majorGridLength = 10;
    protected final int minorGridLength = 5;

    protected boolean isMajorGrid = true;
    protected boolean isMinorGrid = true;

    protected final Stroke thickLineStroke = new BasicStroke(3.0f);
    protected final Stroke thinLineStroke = new BasicStroke(1.0f);

    protected Color axisColor = Color.BLACK;
    protected Color majorGridColor = Color.GRAY;
    protected Color minorGridColor = Color.LIGHT_GRAY;

    protected Stroke axisStroke = thickLineStroke;
    protected Stroke majorGridStroke = thinLineStroke;
    protected Stroke minorGridStroke = thinLineStroke;

    protected final String fontName = "Arial";
    protected Font font = new Font(fontName, Font.BOLD, 12);
    protected FontMetrics fontMetrics;

    protected int x0 = 50;
    protected int y0 = 50;

    Axis(SimplePlot simplePlot) {
        this.simplePlot = simplePlot;
    }

    void setDataSet(Values values) {
    }

    abstract int f(double value);

    public void draw(Graphics g){
        width = simplePlot.getWidth();
        height = simplePlot.getHeight();
        g.setFont(font);
        fontMetrics = g.getFontMetrics();

        x0 = fontMetrics.stringWidth("-10.00E+99") + majorGridLength;
        y0 = 2 * (fontMetrics.getHeight() + fontMetrics.getLeading() ) + majorGridLength;
    }
}
