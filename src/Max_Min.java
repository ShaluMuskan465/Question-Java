import java.util.Scanner;
public class Max_Min {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter your 1st number:- ");
        int a = in.nextInt();
        System.out.println("Enter your 2nd number:- ");
        int b = in.nextInt();
        System.out.println("Enter your 3rd number:- ");
        int c = in.nextInt();

        max(a,b,c);
        min(a,b,c);


    }

    static void max(int a,  int b, int c)  {


        if(a>b && a>c){
            System.out.println("Max number :- "+ a);
        } else if (b>c) {
            System.out.println("Max number:- "+ b);
        } else {
            System.out.println("Max number:- "+ c);
        }

    }


    static void min(int a , int b, int c)  {


        if(a<b && a<c){
            System.out.println("Min number :- "+ a);
        } else if (b<c) {
            System.out.println("Min number:- "+ b);
        } else {
            System.out.println("Min number:- "+ c);
        }

    }



}
