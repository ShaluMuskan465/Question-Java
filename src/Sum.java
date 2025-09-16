import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("Enter your 1st number:- ");
        int n1 = in.nextInt();
        System.out.println("Enter your 2nd number:- ");
        int n2 = in.nextInt();

        int ans= sum(n1,n2);
        System.out.println(ans);


    }

    static int sum(int n1, int n2) {
        return n1+n2;
    }

}
