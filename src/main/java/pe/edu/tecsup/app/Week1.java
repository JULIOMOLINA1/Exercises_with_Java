package pe.edu.tecsup.app;

import java.util.Scanner;

public class Week1 {
    public static void main(String[] args) {
        //Exercises
        Scanner input = new Scanner(System.in);
        //1. Calculate the volume of a cylinder given its height and the radius of its base
        /*double height;
        double radius;
        double volume;

        System.out.println("Enter the height of the cylinder: ");
        height = input.nextDouble();
        System.out.println("Enter the radius of the cylinder base: ");
        radius = input.nextDouble();

        volume = Math.PI*Math.pow(radius, 2)*height;

        System.out.printf("The volume of the cylinder is: %.2f%n", volume);*/

        //2. Determine the total payment for a service, considering a base cost and an additional tax of 12%.
        /*double baseCost;
        double totalPayment;
        System.out.println("Enter the base cost of your service: ");
        baseCost= input.nextDouble();
        totalPayment=baseCost*1.12;

        System.out.printf("The total payment for the service is: %.2f.%n", totalPayment);
        System.out.println("Considering a 12% of tax.");*/

        //3. Calculate the final salary of a worker, taking into account the hours worked, the pay per hour, and bonus percentage
        /*int hoursWorked;
        double hourPay;
        double bonusPercentage;
        double finalSalary;

        System.out.println("Enter the hours worked: ");
        hoursWorked =input.nextInt();
        System.out.println("Enter the pay per hour in $: ");
        hourPay = input.nextDouble();
        System.out.println("Enter the bonus percentage in %: ");
        bonusPercentage = input.nextDouble();

        finalSalary=hoursWorked*hourPay*(1+bonusPercentage/100);

        System.out.printf("The final salary of the worker is: %.2f.%n", finalSalary);*/
        //4. Determine the amount of paint needed to cover a wall, given its width, height and the paint's coverage in square meters per liter.
        /*double painting;
        double widthWall;
        double heightWall;
        double coverage;

        System.out.println("Enter the width of the wall in meters: ");
        widthWall=input.nextDouble();
        System.out.println("Enter the height of the wall in meters: ");
        heightWall=input.nextDouble();
        System.out.println("Enter the paint's coverage in square meters/liter: ");
        coverage=input.nextDouble();

        painting=widthWall*heightWall/coverage;

        System.out.printf("The amount of painting needed in liters is: %.2f.%n", painting);*/

        //5. Calculate the final capital in a savings account, considering a initial deposit and an annual compound interest.
        /*double initialDeposit;
        double compoundInterest;
        double finalCapital;
        int yearsDeposit;

        System.out.println("Enter the initial deposit: ");
        initialDeposit=input.nextDouble();
        System.out.println("Enter the annual compound interest: ");
        compoundInterest=input.nextDouble();
        System.out.println("Enter the number of years of capitalization: ");
        yearsDeposit= input.nextInt();

        finalCapital=initialDeposit*Math.pow((1+compoundInterest/100), yearsDeposit);

        System.out.printf("The final capital in your savings account is: %.2f.%n", finalCapital);*/
        //6. Determine the traveled distance by a vehicle, given its speed in km/h and the travel time in a hours.
        double distanceVehicle;
        double speedVehicle;
        int travelTime;
        System.out.println("Enter the speed of the vehicle in km/h: ");
        speedVehicle=input.nextDouble();
        System.out.println("Enter the travel time in hours: ");
        travelTime= input.nextInt();

        distanceVehicle=speedVehicle*travelTime;
        System.out.printf("The traveled distance of the vehicle is: %.2f.%n", distanceVehicle);

    }
}
