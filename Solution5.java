package Task1;

import java.util.Scanner;

public class Solution5 {
    // Write a java program that taskes the purchase amount as input and calculates the final payable amount after applying the discount.
    //import java.util.Scanner;


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter purchase amount: ");
            double amount = sc.nextDouble();

            double discount;
            if(amount < 500)
                discount = 0;
            else if(amount <= 1000)
                discount = amount * 0.10;
            else
                discount = amount * 0.20;

            double finalAmount = amount - discount;

            System.out.println("Discount: " + discount);
            System.out.println("Final payable amount: " + finalAmount);
        }
    }

