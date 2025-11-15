import java.util.Scanner;
class Zig_Zag {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int Start = 10;
        int End = 1;
        for(int i=1;i<=10;i++){
            System.out.print(Start+",");
            Start--;
            System.err.print(End+",");
            End++;
           
        }
      
    }
}
