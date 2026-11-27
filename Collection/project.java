import java.util.ArrayList;
import java.util.Scanner;

public class project {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<String> tasks=new ArrayList<>();
    
    boolean isTrue=true;
    while (isTrue) {
      System.out.println("--------Menu----------");
      System.out.println("1:-----add task-----");
      System.out.println("2:----view-------");
      System.out.println("3------Remove task-------");
      System.out.println("4-----exit------");
      System.out.println("which operation do you want to perform = ");

      int choice=sc.nextInt();
      sc.nextLine(); //consume

      switch (choice) {
        case 1:
          System.out.println("Enter Task = ");
          String task = sc.nextLine();
          tasks.add(task);
          System.out.println("Task Added");
          break;
          case 2:
            if(tasks.size()==0){
              System.out.println("taks is empty");
            }else{
              System.out.println("Your Tasks");
            for(int i=0; i<tasks.size(); i++){
              System.out.println(tasks.get(i));
            }

            }
            
            break;
            case 3:
              System.out.print("Enter Number of task which you want to delete");
              int index=sc.nextInt();
              index=index-1;
              if(index<0 || index>tasks.size()){
                System.out.println("Invalid input");
              }else{
                tasks.remove(index);
              System.out.println("Task is deleted");


              }
              break;
              case 4:
                isTrue=false;
                System.out.println("good byyyyyyy");
                break;
                default:
                  System.out.println("Invalid input");
          
      }
      
    }
  }
  
}
