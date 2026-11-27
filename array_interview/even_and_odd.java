public class even_and_odd {

  public static void main(String[] args) {
    
    int num[]={12,3,4,5,6,7,8,9};

    System.out.println("the even number");

    for(int i = 1; i<num.length; i++){
      if(num[i]%2==0){
        System.out.println(num[i]);
      }
    }
  }
}