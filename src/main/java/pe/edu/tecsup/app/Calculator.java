package pe.edu.tecsup.app;

import javax.swing.*;
import java.util.Scanner;

public class Calculator {

    public static int readInteger(String msg){
        Scanner in = new Scanner(System.in);
        System.out.println(msg);
        while(!in.hasNextInt()){
            System.out.println("Error, please enter an integer: ");
            in.next();
        }
        return in.nextInt();
    }

    public static void main(String[] args) {
        boolean goon= true;
        while(goon){
            /*System.out.println("Welcome to our calculator");
            System.out.println("Our options are: ");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");

            JOptionPane.showMessageDialog(null,  "Welcome to our calculator"
                    +
                    "\nOur options are:" +
                    "\n1. Addition" +
                    "\n2. Subtraction" +
                    "\n3. Multiplication" +
                    "\n4. Division" +
                    "\n5. Exit" );*/

            int option = Integer.parseInt(JOptionPane.showInputDialog("Welcome to our calculator"
                    +
                    "\nOur options are:" +
                    "\n1. Addition" +
                    "\n2. Subtraction" +
                    "\n3. Multiplication" +
                    "\n4. Division" +
                    "\n5. Exit"+"\nEnter the option you want to: "));

            if (option>0 && option<=4){
                double result=0;
                int value1;
                int value2;
                while(true) {
                    try {
                        value1 = Integer.parseInt(JOptionPane.showInputDialog(null,
                                "Enter the first number: "));
                        break;
                    } catch(NumberFormatException e){
                        JOptionPane.showInputDialog(null, "Error, please enter an integer. ");
                    }
                }
                while(true) {
                    try {
                        value2 = Integer.parseInt(JOptionPane.showInputDialog(null,
                                "Enter the second number: "));
                        break;
                    } catch(NumberFormatException e){
                        JOptionPane.showInputDialog(null, "Error, please enter an integer. ");
                    }
                }
                //int value1= readInteger("Enter the first number: ");
                //int value2 = readInteger("Enter the second number: ");
                boolean validOperation = true;
                switch(option){
                    case 1: result = value1 + value2;
                        break;
                    case 2: result = value1 - value2;
                        break;
                    case 3: result = value1 * value2;
                        break;
                    case 4: if(value2 == 0){
                        JOptionPane.showMessageDialog(null, "Error, this number cannot be 0 ");
                        //System.out.println("Error, this number cannot be 0 ");
                        validOperation =false;
                        } else{
                        result = value1 / value2;}
                        break;
                    default: JOptionPane.showMessageDialog(null, "Error");
                             validOperation = false;
                }
                if(validOperation) {
                    JOptionPane.showMessageDialog(null, "The result is: " + result);
                }
                //System.out.println("The result is: " + result);
            }else if(option == 5){
                JOptionPane.showMessageDialog(null, "Thank you for your visit.");
                //System.out.println("Thank you for your visit.");
                goon =false;
            } else{
                JOptionPane.showMessageDialog(null, "Error, please enter a number between 1 and 5.");
                //System.out.println("Error, please enter a number between 1 and 5.");
            }
        }
    }
}
