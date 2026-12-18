package example.plot.axes;

public class BinSize {

    private static final double[] FACTORS = {
            1.0, 2.0, 2.5, 4.0, 5.0, 10.0
    };

    private static final int[] SUBDIVISIONS = {
            5, 4, 5, 4, 5, 5
    };

    private final double min;
    private final double max;
    private final int bins;

    private double majorTicsStep;
    private int numberOfMinorTics;
    private double low;
    private double high;

    public BinSize(double min, double max, int bins) {

        if (!Double.isFinite(min) || !Double.isFinite(max)
                || min >= max || bins <= 0) {
            throw new IllegalArgumentException(
                    "Required: finite min < max and bins > 0"
            );
        }

        this.min = min;
        this.max = max;
        this.bins = bins;

        calculate();
    }

    /**
     * Calculates a human-readable scale for an axis.
     *
     * @param bins suggested number of axis sections;
     *             the axis should have bins + 1 labels
     */
    private void calculate() {

        double delta = (max - min) / bins;

        double magnitude = Math.floor(Math.log10(delta));
        double base = Math.pow(10.0, magnitude);

        int i = 0;

        do {
            majorTicsStep = base * FACTORS[i];
            numberOfMinorTics = SUBDIVISIONS[i];
            i++;
        }
        while (i < FACTORS.length && majorTicsStep < delta);

        low = Math.floor(min / majorTicsStep) * majorTicsStep;
        high = Math.ceil(max / majorTicsStep) * majorTicsStep;
    }

    public double getMajorTicsStep() {
        return majorTicsStep;
    }

    public int getNumberOfMinorTics() {
        return numberOfMinorTics;
    }

    public double getLow() {
        return low;
    }

    public double getHigh() {
        return high;
    }
}