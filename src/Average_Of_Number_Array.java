public class Average_Of_Number_Array {
    public static void main(String[] args){
            int[] array={30,57,36,28,37};
            result(array);


        }
        static void result(int[] array){
            if(array.length==0){
                System.out.println("false");
                return;
            }
            int sum=0,count=0;
            for(int i=0;i<array.length;i++){
                count=count+1;
                sum=sum+array[i];

            }
            float average=(float)sum/count;
            System.out.println("Average of number :"+average);
        }
    }

