import java.util.Scanner;

public class Circle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the radius:- ");
        float rad = in.nextFloat();

        circle(rad);

    }

    static void circle(float rad) {
        double parameter = (2*3.14*rad);

        double area = (3.14*3.14*rad*rad);

        System.out.println("Circumference of cirlce is "+ parameter);

        System.out.println("Area of cirlce is "+ area);
    }
}
