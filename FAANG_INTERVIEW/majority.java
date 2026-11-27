// Majority element

// given an array number of size n , return the majority elements.

// the majority element is the element that appears more than [n/2]
// times. you may assume that the majority elements always exits in the arrays

// 9/2 = 4.5

import java.util.Arrays;

public class majority {

  public static void main(String[] args) {

    int number[] ={1,5,2,3,2,2,8,2,2};

    // //first method
    // int n = number.length;

    // int fre=1;
    // for(int i = 0; i<n; i++){
    //   for(int j = 1; j<n; j++){
    //     if(number[i]==number[j]){
    //       fre++;
    //     }

    //   }
    //   if(fre>n/2){
    //     System.out.println("majority element = "+number[i]);
    //     break;
    //   }

    // }
    

    //second method 

    // counter variable = i 
    // 0 index expression i -1

    // Arrays.sort(number);
    // int n = number.length;
    // int count=1;

    // for(int i = 1; i<n; i++){
    //   if(number[i]==number[i-1]){
    //     count++;
    //   }else{
    //     count=1;
    //   }
    //   if (count>n/2) {
    //     System.out.println("MJ element = "+number[i]);
        
    //   }

    // }



    //third method 

    // Moore's voting algorithm

    int count=0;
    int cand = 0;
    int n = number.length;

    for(int i=0; i<n; i++){
      if (count==0) {
        cand=number[i];

        
      }
      if (cand == number[i]) {
        count++;
        
      }else{
        count--;
      }

    }
    System.out.println("mj element = "+cand);


  }
}