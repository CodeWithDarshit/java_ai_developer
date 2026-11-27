public class program {

  public static void main(String[] args) {
    
    int num[]={1,2,2,2,3,4,5,6};

    int n = num.length;

    for(int i = 0; i<n; i++){
      int freq=0;

      for(int j = 0; j<n; j++){
        if(num[i]==num[j]){
          freq++;
        }
      }
      if(freq>n/2){
        System.out.println("the mj "+num[i]);
        break;
      }
    }
  }
}