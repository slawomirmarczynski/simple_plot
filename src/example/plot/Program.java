package example.plot;

import javax.swing.*;

public class Program {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
                    JFrame frame = new JFrame("Plot Example");
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.setSize(800, 600);

                    SimplePlot plot = new SimplePlot();
                    double[] x = {1, 2, 3, 4, 5};
                    double[] y = {2, 3, 5, 7, 11};
                    plot.addDataSet(x, y, "r-");
                    frame.add(plot);

                    frame.setVisible(true);
                }
        );
    }
}
