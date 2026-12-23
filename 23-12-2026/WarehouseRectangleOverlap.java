
import java.util.Scanner;

public class WarehouseRectangleOverlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1 and y1 of first rectangle: ");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        System.out.print("Enter x2 and y2 of first rectangle: ");
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();
        System.out.print("Enter x3 and y3 of second rectangle: ");
        int x3 = sc.nextInt();
        int y3 = sc.nextInt();
        System.out.print("Enter x4 and y4 of second rectangle: ");
        int x4 = sc.nextInt();
        int y4 = sc.nextInt();

        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);
        if (width > 0 && height > 0) {
            int area = width * height;
            System.out.println("Zones Overlap: Yes");
            System.out.println("Overlap Area: " + area + " sq.m");
        } else {
            System.out.println("Zones Overlap: No");
            System.out.println("Overlap Area: 0 sq.m");
        }

        sc.close();
    }
}
