public class index {

  public static String reverse(String str){
    String rev = "";

    int n = str.length();
    for(int i = n-1; i>=0; i-- ){
      rev +=str.charAt(i);
    }
    return  rev;
  }

  public static void main(String[] args) {

    String str = "darshit love madi";

    System.out.println(str);
    System.out.println(reverse(str));
    

  }
  
}
