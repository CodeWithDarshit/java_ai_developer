import java.util.Scanner;

public class inde {

  public static void main(String[] args) {
    
    int num[]={1,2,3,4,5,6,7,8,9};

    Scanner sc = new Scanner(System.in);

    System.out.println("enter a number = ");
    int target = sc.nextInt();
    int index = 1;


    for(int i = 0; i<num.length; i++){
      if(num[i]==target){
        index=i;
        break;
      }
    }

    System.out.println("index of"+target +"is"+index);
  }
}