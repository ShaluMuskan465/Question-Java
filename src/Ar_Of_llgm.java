import java.util.Scanner;

public class Ar_Of_llgm {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the base (b) of llgm :- ");
        float b = in.nextFloat();
        System.out.print("Enter the height (h) of llgm :- ");
        float h = in.nextFloat();
        ar_of_llgm(b,h);

    }
    static void ar_of_llgm(float b, float h) {
       double area =  (b*h);
        System.out.println("Area of llgm :-"+area);
    }
}
