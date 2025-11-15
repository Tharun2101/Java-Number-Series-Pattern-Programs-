import java.util.Scanner;
public class Pattern {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int value = scan . nextInt();
        int c =scan.nextInt();
        for(int i=1;i<=5;i++){
            System.out.println(value);
            value*=10;
            value+=c;
        }
    }
}
