package example.plot;

public class Values {
    final double[] values;
    public final double max;
    public final double min;

    public Values(double[] v) {
        values = v.clone();
        double max = values[0];
        double min = values[0];
        for (double value : values) {
            if (value > max) {
                max = value;
            }
            if (value < min) {
                min = value;
            }
        }
        this.max = max;
        this.min = min;
    }
}
