package ru.stepup.geometry;

public class ClosedPolyLine extends PolyLine {

    public ClosedPolyLine(Point... points) {
        super(points);
    }

    public double getLength() {
        return super.getLength() + new Line(super.points[0], super.points[points.length - 1]).getLength();
    }
}
