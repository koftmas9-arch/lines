package ru.stepup.geometry;

import java.util.Objects;

public class Line implements Measurable {

    private Point start;
    private Point end;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    public Line(int startX, int startY, int endX, int endY) {
        this.start = new Point(startX, startY);
        this.end = new Point(endX, endY);
    }

    public Point getStart() {
        return start;
    }

    public void setStart(Point start) {
        this.start = start;
    }

    public Point getEnd() {
        return end;
    }

    public void setEnd(Point end) {
        this.end = end;
    }

    @Override
    public String toString() {
        return String.format("Линия от %s до %s", start.toString(), end.toString());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Line line = (Line) o;
        return Objects.equals(start, line.start) && Objects.equals(end, line.end);
    }

    @Override
    protected Line clone() throws CloneNotSupportedException {
        super.clone();
        return new Line(start.clone(), end.clone());
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }

    public double getLength() {
        return Math.sqrt(Math.pow(start.getX() - end.getX(), 2) + Math.pow(start.getY() - end.getY(), 2));
    }
}
