public class programs {

  static double getAvg(int[] arr){
    int sum = 0;

    for(int i : arr){
      sum+=i;

    }

    int size = arr.length;
    double avg = sum / size;
    return avg;
  }

  static void main(){
    int[] arr = {1,6,9,4};
    System.out.println(getAvg(arr));
  }
}