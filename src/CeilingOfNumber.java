public class CeilingOfNumber {
    public static void main(String[] args){
        int[] arr={12,17,24,28,29,36};
        int target=35;
        int ans=celling(arr,target);
        System.out.println(ans);
    }
    static int celling(int[] arr,int target){
        //what if target element is greater than the last index of array.
        if(target>arr[arr.length-1]){
            return -1;
        }
        int start=0;
        int end= arr.length-1;
        while(start<=end){
            // find the midElement in array.
            int mid=start+(end-start)/2;
            if(target>arr[mid]){
                start=mid+1;
            }else if(target<arr[mid]){
                end=mid-1;
            }else{
                return arr[mid];
            }
        }
        return arr[start];
    }

}
// celling of number is smallest number greater than equal to target element
// Smallest number >= target element

// floor = greatest number<= target element