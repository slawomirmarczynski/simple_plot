package example.plot.axes;

public class Binsize {

    // The method binsize calculate the best human-readable scale. The input
    // parameter sections is the suggested number of sections for the axis,
    // i.e. the axis should be labelled in sections+1 places.

        var factors = [1.0, 2.0, 2.5, 4.0, 5.0, 10.0];
        var subdivisions = [5, 4, 5, 4, 5, 5];
        var delta = (this.max - this.min) / this.bins;
        var magnitude = Math.floor(Math.log(delta) / Math.LN10);
        var base = Math.exp(magnitude * Math.LN10);
        var i = 0;

        do
        {
            this.majorTicsStep = base * factors[i];
            this.numberOfMinorTics = subdivisions[i];
            i++;
        }
        while (i < factors.length && this.majorTicsStep < delta);

        this.low = Math.floor(this.min / this.majorTicsStep) * this.majorTicsStep;
        this.high = Math.ceil(this.max / this.majorTicsStep) * this.majorTicsStep;

}
