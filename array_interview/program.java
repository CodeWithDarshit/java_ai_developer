public class program {

  public static void main(String[] args) {

    int number[]={34,45,67,89,12};

    int max = number[0];

    for(int i =1; i<number.length; i++){
      if(max<number[i]){
        max=number[i];
      }
    }

    System.out.println("the maximum number is"+max);
    
  }
}