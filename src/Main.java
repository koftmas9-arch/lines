public class Main {
    public static void main(String[] args) {
        var point1 = new Point(1,3);
        var point2 = new Point(5,8);
        var point3 = new Point(10,11);
        var point4 = new Point(15,19);

        var line1 = new Line(point1, point2);
        var line2 = new Line(point3, point4);
        var line3 = new Line(point2, point3);

        System.out.println(line3);
        line3.getStart().setX(7);
        line3.getStart().setY(9);
        line3.getEnd().setX(17);
        line3.getEnd().setY(19);
        System.out.println(line3);
        System.out.println("Общая сумма длин: " + (line1.getLength() + line2.getLength() + line3.getLength()));
    }
}