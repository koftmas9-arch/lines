import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        var point1 = new Point(1,5);
        var point2 = new Point(2,8);
        var point3 = new Point(5,3);
        var point4 = new Point(8,9);

        var polyLine = new PolyLine(new Point[]{point1, point2, point3, point4});
        var lines = polyLine.getLines();
        var lineLength = polyLine.getLength();
        System.out.println("Кривая: " + polyLine);
        System.out.println("Длина кривой: " + lineLength);
        System.out.println("Линии кривой: " + Arrays.toString(lines));
        double length = 0;
        for (var line : lines) {
            length += line.getLength();
        }
        System.out.println("Длины равны: " + (length == lineLength));
        System.out.println();

        point2.setX(12);
        lines = polyLine.getLines();
        lineLength = polyLine.getLength();
        System.out.println("Кривая: " + polyLine);
        System.out.println("Длина кривой: " + lineLength);
        System.out.println("Линии кривой: " + Arrays.toString(lines));
        length = 0;
        for (var line : lines) {
            length += line.getLength();
        }
        System.out.println("Длины равны: " + (length == lineLength));
    }
}