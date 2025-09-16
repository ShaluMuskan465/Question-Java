import java.util.Scanner;

public class Ar_Of_Rhombus {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the d1 of rhombus :- ");
        float d1 = in.nextFloat();
        System.out.print("Enter the d2 of rhombus :- ");
        float d2 = in.nextFloat();

        ar_Of_rhombus( d1 , d2);

    }
    static void ar_Of_rhombus(float d1 , float d2){
        double area = (d1*d2)/2;
        System.out.println("area of rhombus is "+ area);
    }
}
