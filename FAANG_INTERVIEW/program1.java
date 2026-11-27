import java.util.Arrays;

public class program1 {

  public static int[] sum(int[]nums){
    for(int i = 1; i<nums.length; i++){
      nums[i]=nums[i]+nums[i-1];
    }
    return nums;
  }

  public static void main(String[] args) {
    int[]sum = {10,20,30,40,50,60,70};
    int[]result = sum(sum);
    System.out.println(Arrays.toString(result));
  }
}