class Fibonacci {
    void printSeries(int limit) {
        int a = 0, b = 1;
        System.out.print("Fibonacci Series: ");
        while (a <= limit) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;      
            b = next;   
        }
    }

    public static void main(String[] args) {
        Fibonacci obj = new Fibonacci();
        obj.printSeries(50);
    }
}

