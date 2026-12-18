import java.util.Scanner;

public class Main {
    public static void main (String[] args){

       Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the temperature: ");
        double temperature = scanner.nextDouble();

        System.out.print("Convert to Celsius or Fahrenheit?(C or F) ");
        String choice = scanner.next().toUpperCase();

        double celOrFah = (choice.equals("C")) ?  (temperature - 32)/1.8 : (temperature * 1.8) + 32 ;
        System.out.printf("%.1f",celOrFah,choice);

        scanner.close();
    }

}