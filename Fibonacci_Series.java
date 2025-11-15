import java.util.Scanner;

public class Fibonacci_Series {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = 1, b = 1;
        System.out.println("Fibonacci Series:");
        System.out.print(a + ", " + b);
        for (int i = 3; i <= 10; i++) {
            int c = a + b;    
            System.out.print(", " + c);
            a = b;              
            b = c;
        }
    }
}

