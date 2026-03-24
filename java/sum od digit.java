class SumDigits {
    int findSum(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum; 
    }

    public static void main(String[] args) {
        SumDigits obj = new SumDigits();
        int result = obj.findSum(1234);
        System.out.println("sum of digits = " + result);
    }
}