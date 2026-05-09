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
            int x = Integer.parseInt(c1);
            int y = Integer.parseInt(c2);
            if (Math.abs(x) > 3 || Math.abs(y) > 4) {
                return "outside";
            }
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
        return "unknown";
    }
}
