import java.util.Scanner;

public class PointPositionDeterminer {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter x coordinate of point:");
        String x = scanner.next();
        System.out.println("Enter y coordinate of point:");
        String y = scanner.next();
        PointPositionDeterminer pointPositionDeterminer = new PointPositionDeterminer();
        System.out.println(pointPositionDeterminer.determinePointPosition(x, y));

    }

    public String determinePointPosition(String c1, String c2) {
        try {
            double dx = Double.parseDouble(c1);
            double dy = Double.parseDouble(c2);
            if (dx != (int) dx || dy != (int) dy) {
                return "not integers coordinates";
            }
            if (Math.abs(dx) > 3 || Math.abs(dy) > 4) {
                return "outside";
            }
            int x = (int) dx;
            int y = (int) dy;
            if (Math.abs(x) == 3 && Math.abs(y) == 4) {
                return "corner";
            }
            if (Math.abs(x) == 3) {
                return "vertical border";
            }
            if (Math.abs(y) == 4) {
                return "horizontal border";
            }
            return "inside";
        }
        catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid integer numbers.");
        }
        return "not numbers coordinates";
    }
}
