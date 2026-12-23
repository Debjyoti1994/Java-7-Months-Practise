import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner myScanner=new Scanner(System.in);
        String input=myScanner.nextLine();
        if (input.length()<10){
            System.out.println(input);
        }
        else {
            String m= String.valueOf(input.charAt(0)+input.length()-2+input.charAt(input.lastIndexOf(input)));
            System.out.println(m);
        }
    }
}
