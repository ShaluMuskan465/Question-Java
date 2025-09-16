import java.util.Scanner;

public class Even_Odd {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("ENTER YOUR NUMBER:- ");
        int a = in.nextInt();

        even_odd(a);

    }

    static void even_odd(int a){

        if (a%2==0) {
            System.out.println("EVEN NUMBER:- " + a);
        } else {
            System.out.println("ODD NUMBER:- "+ a);
        }
    }
}
