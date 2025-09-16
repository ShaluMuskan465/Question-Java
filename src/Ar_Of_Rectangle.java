import java.util.Scanner;

public class Ar_Of_Rectangle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter breadth of rectangle:-  ");
        float breadth = in.nextFloat();
        System.out.print("Enter length of rectangle:-  ");
        float length = in.nextFloat();

        ar_of_rectangle(breadth,length);

    }
    static void ar_of_rectangle(float breadth, float length) {
        System.out.println("Area of rectangle :- " + (breadth*length));
    }
}
