public class Target_Element_BinarySearch {
    public static void main(String[] args){
        int[] arr={34,48,58,60,80};
        int target =34;
        int ans=result(arr,target);
        System.out.println(ans);

    }
    static int result(int[] arr, int target){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
            if(target>arr[mid]){
                start=mid+1;
            }else{
               end=mid-1;
            }
        }
        return -1;

    }
}
