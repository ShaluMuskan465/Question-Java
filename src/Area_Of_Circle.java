import java.util.Scanner;

public class Area_Of_Circle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the radius of circle:- ");
        int rad = in.nextInt();

        area_of_circle(rad);

    }

    static void area_of_circle(int rad){

        int area_of_circle = ((22/7)*rad*rad );
        System.out.println(area_of_circle);
    }
}
