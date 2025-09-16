import java.util.Scanner;

public class Area_Of_Triangle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the base of triangle:- ");
        float base = in.nextFloat();
        System.out.println("Enter the base of triangle:- ");
        float height = in.nextFloat();

        area_Of_Triangle(base,height);


    }

    static void  area_Of_Triangle(float base, float height) {
        double area_of_triangle = (0.5 * base *height);

        System.out.println(area_of_triangle);
    }

}
