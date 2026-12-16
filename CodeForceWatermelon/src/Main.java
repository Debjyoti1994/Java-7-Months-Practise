import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner myScanner=new Scanner(System.in);
        int z= myScanner.nextInt();
        if ((z%2==0)&&(z>2)){
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
    }
}
