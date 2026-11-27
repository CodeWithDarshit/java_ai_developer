public class bbubble {

  static  void buble(int[] nums){

    int n = nums.length;

    for(int i = 0; i<n-1; i++){
      for(int j = 0; j< n-1-i; j++){
        if(nums[j]> nums[j+1]){
          int temp = nums[j];
          nums[j]= nums[j+1];
          nums[j+1]=temp;
        }
      }
    }
  }

  public static void main(String[] args) {
    
    int[] nums= {1,2,3,4,5,8,7,6};
    System.out.println("before sorting");

    for(int x: nums)
      System.out.println(x+"");

    buble(nums);

    System.out.println("\n after soritng");

    for(int x: nums)
      System.out.println(x+ " ");
  }
}