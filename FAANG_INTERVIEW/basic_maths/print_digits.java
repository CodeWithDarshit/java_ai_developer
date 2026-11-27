static void print_digits(int num){
  //agar mere num = 0 , to main rukjayenge 
  // agar mere num!=0 nahi hai to  to mein processing karta rahunga 

  while(num!=0){
    int digit = num%10;
    System.out.println(digit);

    //last digitss remove 

    num = num/10;
  }

}

static void main(){

  int num = 53127;
  print_digits(num);

}