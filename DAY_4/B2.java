package DAY_4;

import java.util.Scanner;

class point {
    int x, y;

    public point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    static double distance(point p1, point p2) {
        return Math.sqrt(Math.pow(p2.x - p1.x, 2) + Math.pow((p2.y - p1.y), 2));
    }

}

public class B2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter x1 and y1");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();

        System.out.println("Enter x2 and y2");
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();

        point obj = new point(x1, y1);
        point obj1 = new point(x2, y2);

        double ans = point.distance(obj, obj1);

        System.out.println("the distance is:" + ans);
    }
    
}
