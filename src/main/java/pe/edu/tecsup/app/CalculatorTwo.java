package pe.edu.tecsup.app;

import java.util.Scanner;

public class CalculatorTwo {
    public static int readInteger(String msg){
        System.out.println(msg);
        Scanner input = new Scanner(System.in);

        while(!input.hasNextInt()){
            System.out.println("Error, enter a correct number please try again");
            input.next();
        }
        return input.nextInt();
    }
    public static double calculate(int a, int b, int option){
        return switch(option){
            case 1 -> a + b;
            case 2 -> a - b;
            case 3 -> a * b;
            case 4 -> (b !=0)? a/b:0;
            default-> {
                System.out.println("Invalid option. Try again");
                yield 0;
            }
        };
    }
    public static void main(String[] args) {

        int a, b, option;
        double result;

        System.out.println("Welcome to our calculator app.");

        do{
            System.out.println("1. Addition.");
            System.out.println("2. Subtraction.");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");

            option = readInteger("Choose an operation");

            a = readInteger("Enter the first number: ");
            b = readInteger("Enter the second number");

            result = calculate(a, b, option);

            if(option==4 && b==0){
                System.out.println("Error, division by zero is not allowed. Try again.");
            }
        } while(option == 4 && b == 0);
        System.out.println("Result: " + result);
    }
}
