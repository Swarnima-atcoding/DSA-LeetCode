package Arrays.Sliding_window;

public class MaxAvg{
    public double findMaxAverage(int[] nums, int k) {
        int sum = 0;
        for ( int i = 0; i < k ; i++){
            sum += nums[i];
        }
        double maxsum = sum;
        
        for(int i = k; i < nums.length; i++){
            sum = sum - nums[i-k] + nums[i];
            maxsum = Math.max(maxsum, sum);
        }
        double avg = (nums.length > 0) ? (maxsum / k ) : (0.0);
    return avg;
    }
public class Main {
    public static void main(String[] args) {
        MaxAvg maxAvg = new MaxAvg();
        int[] nums = {1, 12, -5, -6, 50, 3};
        int k = 4;
        double result = maxAvg.findMaxAverage(nums, k);
        System.out.println("Maximum Average: " + result);
    }
    
}
}
