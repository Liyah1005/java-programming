class Armstrong{
      boolean isArmstrong(int num){
         int original = num, sum =0,rem;
  
         while (num > 0){
          rem = num % 10;
          sum += rem * rem * rem;
          num /=10;
         }
       return sum == original;
      }
     public static void main(String[] args){
        Armstrong obj = new Armstrong();
       int num = 153;
 
      if(obj.isArmstrong(num))
         System.out.println(num + "is Armstrong");
      else
        System.out.println(num + "is not Armstrong");
    }
  }

