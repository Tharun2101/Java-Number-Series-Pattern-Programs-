import java.util.Scanner;
public class Prime_Num {
    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    for(int i=1;i<=20;i++){
        int count = 0;
        for(int j=1;j<=i;j++){
            if(i%j==0){
                count++;
            }
        }
        if(count == 2){
            System.out.println(i);
        }
        
    }
    }
    
}





