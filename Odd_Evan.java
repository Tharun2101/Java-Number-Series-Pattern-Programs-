import java.util.Scanner;
class Odd_Evan{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        for(int i=1;i<=20;i++){
        if( i%2==1){
          System.err.println("Odd_Num = "+i); 
        } 
        else{
           System.err.println("Evan_Num = "+i); 
        }
        }
       
    }
}