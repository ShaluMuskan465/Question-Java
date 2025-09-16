import java.util.Scanner;

public class Ar_Of_Isosceles_Triangle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the base (b) of triangle:- ");
        float b = in.nextFloat();
        System.out.print("Enter the  same side (a) of triangle:- ");
        float a = in.nextFloat();

        ar_Of_Isosceles_Triangle(b,a);

    }

    static  void ar_Of_Isosceles_Triangle(float b, float a) {
        double area = (b/4)*Math.sqrt(4*a*a-b*b);
        System.out.println("Area of isosceles triangle is "+area);
    }

}
