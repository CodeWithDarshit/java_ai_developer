public class program {

  static int program(int[]nums){
    int s = 0, e = nums.length-1;

    while (s<e) {
      int mid = s +(e-s)/2;

      if(nums[mid]<=nums[e])
        s = mid +1;
      else 
        e = mid;
      
    }
    return s;
  }

  public static void main(String[] args) {
    int[]nums={10,20,30,-1,-4};
    System.out.println(program(nums));
  }
}