import java.util.Arrays;

public class Shuffle_Array {
    public static void main(String[] args){
        int[] nums={10,11,12,13,14,15,16,17,18,19};
        int[] answer=result(nums);
        System.out.println(Arrays.toString(answer));

    }
    static int[] result(int[] nums){
        int[] ans = new int [nums.length];
        int[] arr1=new int[nums.length/2];
        int[] arr2=new int[nums.length/2];
        for(int i=0;i<nums.length;i++){
            arr1[i]=nums[i];
            arr2[i]=nums[nums.length/2];
            ans[i]=arr1[i];
             ans[i+1]=arr2[i];
        }
        return ans ;
    }

}
