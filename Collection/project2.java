import java.util.ArrayList;
import java.util.Scanner;

public class project2 {

  public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    ArrayList<String> tasks = new ArrayList<>();

    while (true) {
      System.out.println("-------------ToDo App----------------");
      System.out.println("1-----------add task---------");
      System.out.println("2--------view task---------");
      System.out.println("3--------remove task--------");
      System.out.println("4--------exit---------");
      System.out.println("enter your choice");

      int choice = sc.nextInt();
      sc.nextLine();

      switch (choice) {
        case 1:
          System.out.println("enter task: ");
          String task = sc.nextLine();
          tasks.add(task);
          System.out.println("task is good");

          
          break;
      
        case 2:
          if(tasks.isEmpty()){
            System.out.println("No tasks availabale");
          }else{
            System.out.println("\n-----task list-------");

            for(int i =0; i<tasks.size(); i++){
              System.out.println((i+1)+" ."+tasks.get(i));
            }
          }
          break;

          case 3:
            if(tasks.isEmpty()){
              System.out.println("task list is empty");
            }else{
              System.out.println("enter task number");
              int index = sc.nextInt();

              if(index>=1 && index<=tasks.size()){
                tasks.remove(index-1);
                System.out.println("task is remove");
              }else{
                System.out.println("invalid number");
              }
            }
            break;
            case 4:
              System.out.println("thank uyou");
              sc.close();
              return;

              default:
                System.out.println("invalid choice");
      }
      
    }
  }
  
}
