public class Target_Element_InfiniteArray {
    public static void main(String[] args){
        int[] nums={12,14,17,23,26,35,47,56};
        int target=66;
        int answer=result(nums,target);
        System.out.println(answer);
    }
    static int result(int[] nums,int target){
        int start=0;
        int end=1;
        while( end<nums.length && target>nums[end]){
            int newStart=end+1;
            end=end+(end-start+1)*2;
            start=newStart;
        }
        if (end > nums.length) {
            end=nums.length-1;
        }
        return binarySearch( nums, target, start, end);
    }
    static int binarySearch(int[] nums,int target,int start,int end){
        while(start<=end){
        int mid =start+(end-start)/2;
        if(target>nums[mid]){
            start=mid+1;
        }else if(target<nums[mid]){
            end=mid-1;
        }else{
            return mid;
        }
        }
        return -1;
    }
}
