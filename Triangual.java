import java.util.Scanner;
public class Triangual {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int N = 10;
        System.out.print("Triangual_Series =");
        for(int i=1;i<=N;i++){
           int k =i*(i+1)/2;
           System.out.print(k+",");
        }
    }
    
}
