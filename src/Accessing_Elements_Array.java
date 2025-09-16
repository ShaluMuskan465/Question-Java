public class Accessing_Elements_Array {
    public static void  main(String[] args){
      int[] array={12,15,18,20,17};

result(array);
    }
    static void result(int[] array){
     if(array.length==0){
         System.out.println("false");
         return;
     }
     for(int i=0;i<array.length;i++){
         System.out.println("element at"+ " "+i+" index:"+array[i]);
     }
    }
}
