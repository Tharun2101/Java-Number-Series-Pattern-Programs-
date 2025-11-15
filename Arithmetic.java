import java.util.Scanner;
public class Arithmetic {
   public static void main(String[] args) {
     Scanner scan = new Scanner(System.in);
     int value = 5;
     System.out.print("Arithmetic value = 5 ,");
     for(int i=1;i<=10;i++){
        value+=5;
        System.out.print(value+",");
     }
   } 
}
