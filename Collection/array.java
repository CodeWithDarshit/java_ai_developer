import java.util.*;

public class array {

  public static void main(String[] args) {
    //how to create an array list


    ArrayList<String> list = new ArrayList<String>();

    //how to add element 


    list.add("tony");
    list.add("stark");

    //how to insert

    list.add(1,"iron");

    //how to access 
    System.out.println(list);
    System.out.println(list.get(1));

    //how to change an element

    list.set( 0, "iron man");
    System.out.println(list.get(0));


    //how to remove

    list.remove(1);
    System.out.println(list);
    //list.clear();
    System.out.println("this is list = "+list);

    //how to run a loop
    
    for(int i = 0; i<list.size(); i++){
      System.out.println(list.get(i));
    }
    

  }

}