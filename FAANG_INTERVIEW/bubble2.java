import java.util.Arrays;

public class bubble2 {

  public static void main(String[] args) {

    int num[]={10,20,40,50,30,70};
    
    int n = num.length; 

    for(int i = 0; i<n-1; i++){
      for(int j = 0; j<n-1-i; j++){
        if(num[j]<num[j+1]){
          int temp = num[j];
          num[j]=num[j+1];
          num[j+1]=temp;
        }
      }
    }

    System.out.println("the bubble sort is "+Arrays.toString(num));


  }
}