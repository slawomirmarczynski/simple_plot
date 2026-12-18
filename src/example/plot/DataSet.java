package example.plot;

public class DataSet {
    final Code code;
    final Values x;
    final Values y;

    DataSet(double[] x, double[] y) {
        this(x, y, "k-");
    }

    DataSet(double[] x, double[] y, String codeString) {
        this.code = new Code(codeString);
        this.x = new Values(x);
        this.y = new Values(y);
    }
}
