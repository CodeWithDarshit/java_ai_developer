public class linear {

  public static int linear(int[] nums, int target){
    for(int i = 0; i<nums.length; i++){
      if(nums[i]==target){
        return i;
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    int[] nums = {10,2,3,4,5,-3};
    int target = 0;

    int result = linear(nums, target);

    if(result!=-1){
      System.out.println("the found"+result);
    }else{
      System.out.println("not foujnd ");
    }
  }
}