import java.util.Arrays;

public class reverse {

  public static void main(String[] args) {
    
    int num[]={1,2,3,4,5,6,7,8,9};

    int start = 0, end=num.length-1;

    while (start<end) {
      int temp = num[start];
      num[start]=num[end];
      num[end]=temp;
      start++;
      end--;
      
    }

    System.out.println("the num is "+Arrays.toString(num));
  }
}