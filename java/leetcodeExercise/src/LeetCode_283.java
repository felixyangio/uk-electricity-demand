public class LeetCode_283 {

    public static void main(String[] args) {
        int nums[] = {1,0,3,4,0,5,6};
        nums = moveZeros(nums);
        for (int i = 0 ; i <nums.length;i++)
            System.out.print(nums[i] + " ");
    }

    public static int [] moveZeros(int nums[]){
        int slow = 0;

        for (int fast = 0; fast < nums.length; fast++){
            if (nums[fast] != 0){
                nums[slow] = nums[fast];
                slow ++;
            }
        }

        while (slow < nums.length){
            nums[slow] = 0;
            slow++;
        }
        return nums;
    }

}
