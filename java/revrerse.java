 class ReverseNumber{
  2     int reverse(int num){
  3         int rev =0;
  4         while (num > 0){
  5             rev = rev * 10 +(num % 10);
  6             num /=10;
  7         }
  8         return rev;
  9     }
 10     public static void main(String[] args){
 11         ReverseNumber obj = new ReverseNumber();
 12         int result = obj.reverse(1234);
 13         System.out.println("Reversed number = "+ result);
 14     }
 15 }
~
~
