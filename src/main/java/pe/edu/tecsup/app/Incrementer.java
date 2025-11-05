package pe.edu.tecsup.app;

import java.util.Scanner;

public class Incrementer {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Please enter a number: ");
        int number = in.nextInt();
        System.out.println("The prime numbers are: ");
        int p=0;
        for(int i = 2; i<=number; i++){

            boolean isPrime = true;

            for(int j = 2; j < i;j++){

                if(i % j ==0){
                    isPrime =false;
                    break;
                }
            }
            if(isPrime){
                System.out.println(i);
                p++;
            }
        }
        System.out.println("The number of prime numbers is: " + p);
    }
}
