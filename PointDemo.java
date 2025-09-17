class Point {
    double x;
    double y;

    Point() {
        x = 0.0;
        y = 0.0;
    }

   
    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    double getX() {
        return x;
    }

    double getY() {
        return y;
    }

   
    void set(double a, double b) {
        x = a;
        y = b;
    }

    
    static double Distance(Point p1, Point p2) {
        double dx = p2.x - p1.x;
        double dy = p2.y - p1.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    
    void display() {
        System.out.printf("(%.2f , %.2f)\n", x, y);
    }
}


public class PointDemo {
    public static void main(String[] args) {
        System.out.println("Name: Shriyanshu Kashyap");
        System.out.println("Roll No: 24csu194\n");

        Point p1 = new Point(2, 3);
        Point p2 = new Point(7, 8);

        System.out.print("Point 1: ");
        p1.display();
        System.out.print("Point 2: ");
        p2.display();

        double d = Point.Distance(p1, p2);
        System.out.printf("Distance between points = %.2f\n", d);
    }
}