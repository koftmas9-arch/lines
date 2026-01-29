package ru.stepup.main;

import ru.stepup.geometry.ClosedPolyLine;
import ru.stepup.geometry.Measurable;
import ru.stepup.geometry.Point;
import ru.stepup.geometry.PolyLine;

public class Main {

    public static void main(String[] args) {
        var point1 = new Point(1,5);
        var point2 = new Point(2,8);
        var point3 = new Point(5,3);
        var point4 = new Point(8,9);

        var polyLine = new PolyLine(point1, point2, point3, point4);
        var closedPolyLine = new ClosedPolyLine(point1, point2, point3, point4);

        System.out.println("Длина ломаной: " + polyLine.getLength());
        System.out.println("Длина замкнутой ломаной: " + closedPolyLine.getLength());
        System.out.println("Общая длина: " + getLength(polyLine, closedPolyLine));
    }

    public static double getLength(Measurable... measurables) {
        double length = 0;
        for (var measurable : measurables) {
            length += measurable.getLength();
        }
        return length;
    }
}