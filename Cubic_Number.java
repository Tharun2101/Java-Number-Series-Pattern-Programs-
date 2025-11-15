import java.util.Scanner;
public class Cubic_Number {
    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    int Value = 0;
    System.err.print("Cubic_Number Series = ");
    for(int i=1;i<=10;i++){
        Value = i*i*i+1;  
        System.err.print(Value+","); 
    }
        
    }
}
