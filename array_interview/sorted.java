public class sorted {

  public static void main(String[] args) {
    
    int num[]={1,2,3,4,5,6,7,8,9};

    boolean sorted = true;

    for(int i = 0; i<num.length-1; i++){
      if(num[i]<num[i+1]){
        sorted = false;
        break;
      }
    }

    System.out.println("the minimum is "+sorted);


  }
}