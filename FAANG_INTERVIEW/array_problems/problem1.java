public class problem1 {

  static double getAvg(int[] arr){
    double sum = 0;

    for(int i : arr){
      sum+=i;

    }
    int size = arr.length;
    double avg = sum/size;

    return avg;
  }

  static void main(){
    int[] arr = {2,4,5,7};
    System.out.println(getAvg(arr));
  }


}