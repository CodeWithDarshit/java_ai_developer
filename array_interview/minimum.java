public class minimum {

  
  public static void main(String[] args) {
    
    int number[]={1,2,3,45,67,8};

    int max = number[0];

    for(int i = 1; i<number.length; i++){
      if(max<number[i]){
        max=number[i];
      }
    }

    System.out.println("the max number is "+max);
  }
}