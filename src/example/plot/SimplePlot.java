package example.plot;

import example.plot.axes.XAxis;
import example.plot.axes.YAxis;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;
import java.util.List;

public class SimplePlot extends JPanel {
    final List<DataSet> dataSets = new LinkedList<>();
    private final XAxis xAxis;
    private final YAxis yAxis;

    SimplePlot(){
        xAxis = new XAxis(this);
        yAxis = new YAxis(this);
    }

    public void addDataSet(double[] x, double[] y, String codeString) {
        dataSets.add(new DataSet(x, y, codeString));
    }

    public void clearDataSets() {
        dataSets.clear();
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        for (DataSet dataSet : dataSets) {
            // sprawdzenie min i max dla osi X i Y
//            xAxis.setRangeFrom(dataSet.x);
//            yAxis.setRangeFrom(dataSet.y);
        }
        xAxis.draw(g);
        yAxis.draw(g);
        for (DataSet dataSet : dataSets) {
//            dataSet.draw(g, xAxis, yAxis);
        }
//        title.draw(g, getWidth(), getHeight()); //? getWidth() and getHeight() ???
//        xlabel.draw(g, getWidth(), getHeight());
//        ylabel.drwa(g, getWidth(), getHeight());
    }
}
