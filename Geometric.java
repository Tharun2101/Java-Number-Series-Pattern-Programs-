import java.util.Scanner;
public class Geometric {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int value = 1;
        int count_Value = scan.nextInt();
        System.out.println("Geometric Value =");
        for(int i=1;i<=10;i++){
            value*=count_Value;
            System.out.print(value+",");
        }
    }
}
