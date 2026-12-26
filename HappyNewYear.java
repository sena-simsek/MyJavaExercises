
import java.util.Scanner;

public class HappyNewYear {
    public static void main (String[] args) throws InterruptedException{
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many seconds till New Year?");
        int start = scanner.nextInt();

        for(int i = 1; i<=start;i++){
            System.out.println(i);
            Thread.sleep(1000);

        }

        System.out.println("HAPPY NEW YEAR!!!!");

        scanner.close();
    }

}