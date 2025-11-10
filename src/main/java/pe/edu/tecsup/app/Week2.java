package pe.edu.tecsup.app;

import java.util.Scanner;

public class Week2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        /*double priceBook;
        int quantity;
        double amountPay;

        System.out.println("Enter the book price: ");
        priceBook= input.nextDouble();;
        System.out.println("Enter the quantity of the books purchased : ");
        quantity=input.nextInt();

        amountPay=priceBook*quantity*0.8;

        System.out.printf("The amount to pay is: %.2f.%n", amountPay);
        System.out.println("With a 20% discount.");*/

        /*double tariffHour;
        int hours;
        double discount;
        double amountPay;

        System.out.println("Enter the tariff per hour: ");
        tariffHour=input.nextDouble();
        System.out.println("Enter the number of hours of used: ");
        hours=input.nextInt();

        discount=0.1*tariffHour*hours*(hours/5);

        amountPay=tariffHour*hours-discount;
        System.out.printf("The final amount to pay is: %.2f.%n ", amountPay);

        double priceClothing;
        double quantityClothing;
        double amountPayClothing;

        System.out.println("Enter the price of each clothing: ");
        priceClothing=input.nextDouble();
        System.out.println("Enter the quantity purchased: ");
        quantityClothing=input.nextInt();

        amountPayClothing=priceClothing*quantityClothing*0.75;
        System.out.printf("The final amount to pay is: %.2f.%n", amountPayClothing);

        System.out.println("Welcome, enter the amount of money will be donated: ");

        double donation;
        donation = input.nextDouble();

        System.out.println("To the animal shelter: "+donation*0.35);
        System.out.println("To the recycling center: "+donation*0.29);
        System.out.println("To the community kitchen: "+donation*0.36);

        System.out.println("Which major are you studying: ");
        System.out.println("1. Systems Engineering.");
        System.out.println("2. Software Engineering.");
        System.out.println("3. Data Science. ");
        System.out.println("Enter your option: ");
        int major = input.nextInt();
        System.out.println("Enter your monthly payment: ");
        double payment = input.nextDouble();;
        double newPayment=0;

        switch (major){
            case 1: newPayment=payment*1.05;
            break;
            case 2: newPayment = payment*1.04;
            break;
            case 3: newPayment = payment*1.03;
            break;
            default: System.out.println("The option must be between 1 and 3.");
        }
        System.out.println("The new monthly payment for your major is: "+newPayment);*/

        System.out.println("Which is the patient's condition: ");
        System.out.println("1. Critical(Severe bleeding, difficulty breathing).");
        System.out.println("2. Moderate(High fever, intense pain).");
        System.out.println("3. Mild(Mild symptoms, general consultation). ");
        System.out.println("Please, enter the number: ");
        int condition = input.nextInt();
        System.out.println("The patient priority level is: ");

        switch(condition){
            case 1: System.out.println("High. ");
            break;
            case 2:  System.out.println("Moderate.");
            break;
            case 3:  System.out.println("Low.");
            break;
            default: System.out.println("The condition must be between 1 and 3.");
        }
        input.close();
    }
}