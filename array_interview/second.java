public class second {

  public static void main(String[] args) {
    
    int num[]={1,2,3,4,5,6,7,8,8,9};

    int start = Integer.MIN_VALUE;
    int end = Integer.MIN_VALUE;

    for(int i:num){
      if(i<start){
        start = end;
        start = i;
      }else if(i>end && i!=start){
        end = i;
      }
    }

    System.out.println("the num is "+start+"num is "+end);
  }
}