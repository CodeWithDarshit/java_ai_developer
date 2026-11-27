package chapter1;

import java.util.Scanner;

public class array {

  public static void main(String[] args){

      //how to create an array

      // int age[]={10, 21, 22, 24,25};

      //how to access 

      // System.out.println(age[2]);
      // System.out.println(age[3]);

      //how to change

      // age[2]=30;

      // System.out.println(age[2]);

      // for(int i = 0; i<5; i++){
      //   System.out.println(age[i]);
      // }

      // System.out.println("for each");

      // for(int i:age){  //foreach
      //   System.out.println(i);
      // }


      // int age[]=new int[5];
      // //how to insert

      // age[0]=23;
      // age[1]=20;

      // for(int i:age){
      //   System.out.println(i);



      // }

      Scanner sc = new Scanner(System.in);
      System.out.println("how many student want to add");

      int size = sc.nextInt();

      int age[]=new int[size];

      for(int i =0; i<size; i++){
        age[i]=sc.nextInt();
      }

      System.out.println("student list");

      for(int i:age){
        System.out.println(i);
      }



  }


}