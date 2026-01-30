package ru.stepup.main;

import ru.stepup.geometry.ClosedPolyLine;
import ru.stepup.geometry.Measurable;
import ru.stepup.geometry.Point;
import ru.stepup.geometry.PolyLine;

public class Main {

    public static void main(String[] args) {
        Point point1 = new Point(0, 0);
        java.awt.Point point2 = new java.awt.Point(0, 0);
        System.out.println(point1);
        System.out.println(point2);
    }

    public static double pow(String x, String y) {
        return pow(parseInt(x), parseInt(y));
    }

    public static double pow(int x, int y) {
        return Math.pow(x, y);
    }

    public static int parseInt(String s) {
        return Integer.parseInt(s);
    }

    public static double getLength(Measurable... measurables) {
        double length = 0;
        for (var measurable : measurables) {
            length += measurable.getLength();
        }
        return length;
    }
}