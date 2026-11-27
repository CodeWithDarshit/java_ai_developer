public class selection {

  static void selection(int nums[]){

    int n = nums.length;

    for(int i = 0; i<nums.length; i++){

      int min_index =i;

      for(int j = 0; i<nums.length; i++){
        if(nums[min_index]>nums[j]){
          min_index = j;
        }
      }

      int temp = nums[i];
      nums[i]=nums[min_index];
      nums[min_index] = temp;
    }
  }
  public static void main(String[] args) {
    int nums[]= {10,2,3,4,5,1};
    selection(nums);

    for(int x:nums){
      System.out.println(x+"");
    }
  }
}