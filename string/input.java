import java.util.Scanner;
public class input {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in); 

    System.out.println("enter your name");
    //String str = sc.next();

    String str = sc.nextLine();

    System.out.println("your name = "+str);

    sc.close();
  }
  
}
