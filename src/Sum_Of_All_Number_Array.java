public class Sum_Of_All_Number_Array {
    public static void main(String[] args){
        int[] array={30,57,36,28,37};
        result(array);


    }
    static void result(int[] array){
        if(array.length==0){
            System.out.println("false");
            return;
        }
        int sum=0;
        for(int i=0;i<array.length;i++){
          sum=sum+array[i];
        }
        System.out.println("Sum of all element :"+sum);
    }
}
