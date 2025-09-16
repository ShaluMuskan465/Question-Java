public class Max_Element_Array {
    public static void main(String[] args){
    int[] arr={46,67,85,34,56};
    int  max =arr[0];
    int index=0;

    for(int  i=1;i<arr.length;i++){
        if(arr[i]>max){
            max=arr[i];
            index=i;
        }

    }
        System.out.println(max);
        System.out.println(index);

}
}