package Arrays.Sliding_window;

public class MinLength {
      public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int sum = 0;
        int minLength = Integer.MAX_VALUE;

        for(int right = 0; right < nums.length; right++){
            sum += nums[right];

            while(sum >= target){
                minLength = Math.min(minLength , right - left + 1);

                sum -= nums[left];
                left ++;
            }
        }
        return minLength == Integer.MAX_VALUE ? 0 : minLength ;
    
    }
    public class Main{
        public static void main(String[] args) {
            MinLength minLength = new MinLength();
            int target = 7;
            int[] nums = {2,3,1,2,4,3};
            int result = minLength.minSubArrayLen(target, nums);
            System.out.println("Minimum Length: " + result);
        }
    }
}
