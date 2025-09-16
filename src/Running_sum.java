import java.util.Arrays;

public class Running_sum {
    public static void main(String[] ans){
        int[] nums={1,3,5,6,7};
        int[] answer=result(nums);
        System.out.println(Arrays.toString(answer));

    }
    static int[] result(int[] nums){
        int[] ans = new int[nums.length];
        ans[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            ans[i]=nums[i]+ans[i-1];
        }
        return ans;
    }
}
