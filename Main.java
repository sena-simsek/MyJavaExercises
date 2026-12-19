import java.util.Scanner;

public class Main {
    public static void main (String[] args){

       Scanner scanner = new Scanner(System.in);

        double first;
        double second;
        char operator;
        double result = 0;
        boolean valid = true;

        System.out.print("Enter the first number: ");
        first = scanner.nextDouble();

        System.out.print("Enter an operator (+, -, *, /, ^): ");
        operator = scanner.next().charAt(0);

        System.out.print("Enter the second number: ");
        second = scanner.nextDouble();

        switch(operator){
            case '+' -> result = first + second;
            case '-' -> result = first - second;
            case '*' -> result = first * second;
            case '/' -> {
                if (second == 0){
                    System.out.println("Cannot divide by zero!");
                    valid = false;
                } else {
                    result = first / second;
                }
            }
            case '^' -> result = Math.pow(first,second);
            default -> {
                System.out.println("Invalid operator!");
                valid = false;
            }
        }
        if (valid){
            System.out.println(result);
        }

        scanner.close();
    }

}