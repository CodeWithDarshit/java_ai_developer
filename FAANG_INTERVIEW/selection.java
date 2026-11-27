public class selection {

  public static void main(String[] args) {

    int age[]={10,4,6,2,9};

    int n = age.length;

    for(int i=0; i<n-1; i++){
      int small = i;
      for(int j = i+1; j<n; j++){
        if (age[small]>age[j]) {
          small=j;
          
        }
      }
      int temp = age[small];
      age[small]=age[i];
      age[i]=temp;

    }
    for(int i=0; i<n; i++){
      System.out.println(age[i]+ "");
    }
    
  }
  
}
