package ru.stepup.geometry;

import java.util.Arrays;

public class PolyLine implements Measurable{

    Point[] points;

    public PolyLine(Point... points) {
        this.points = points;
    }

    @Override
    public String toString() {
        return "Линия " +
                Arrays.toString(points);
    }

    public Line[] getLines() {
        Line[] lines = new Line[points.length - 1];
        for (int i = 0; i < points.length - 1; i++) {
            lines[i] = new Line(points[i], points[i + 1]);
        }
        return lines;
    }

    public double getLength() {
        var lines = getLines();
        double length = 0;
        for (Line line : lines) {
            length += line.getLength();
        }
        return length;
    }
}
