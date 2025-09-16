public class Multiplication_Of_Array_At_Even_Index {
    public static void main(String[] args){
            int[] array={30,57,36,28,37};
            result(array);


        }
        static void result(int[] array){
            if(array.length==0){
                System.out.println("false");
                return;
            }
            int mul=1;
            for(int i=0;i<array.length;i++){
               if(i%2==0){
                   mul=mul*array[i];
               }
            }
            System.out.println("multiplication  of element at even index  :"+mul);
        }
    }

