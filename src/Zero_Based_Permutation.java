import java.util.Arrays;

public class Zero_Based_Permutation {
    public static void main(String[] args){
        int[] nums={0,1,3,5,4,2,6};
        int[] answer=result(nums);
        System.out.println(Arrays.toString(answer));

    }
    static int[] result(int[] nums){
       int[] ans= new int[nums.length];
       for(int i=0;i<nums.length;i++){
           ans[i]=nums[nums[i]];
       }
       return ans;
    }
}
