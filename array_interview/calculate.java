public class calculate {

  
  public static void main(String[] args) {
    
    int num[]={12,3,4,5,6,7,8,9,0,4};

    int sum = 1;

    for(int i = 1; i<num.length; i++){
      sum+=num[i];
    }

    System.out.println("the sum is "+sum);
  }
}