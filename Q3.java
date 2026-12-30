/* 

Name: Monan Paul
Date: 9/11/2026
Instructor: Dr. Ranrang Feng
Description: a Java program that accepts an integer (n) and computes the value of
n+nn+nnn+nnnn.

*/ 

import java.util.Scanner;

public class Q3 
{
    public static void main(String[] args)
    {
        //asking the user to enter a number

        Scanner input = new Scanner (System.in);
        System.out.print("What would you like to enter a number: ");

        //creating the variable num to store the user input

        int num = input.nextInt();

        //creating the variable sum to store the value of the outcome of the loop

        int sum = 0;
        int n = 0;

        //closing the scanner
        input.close();

        //creating a loop to calculate the sum
        
        for ( int i = 0; i <= 3; i++)
        {
            n =(n* 10 ) + num;
            
            //adding the value of num to sum
            sum += n;


            //creating the if else statement to print the output once the first 4 numbers are added together, and print out equal sign to show the sum
            if ( i < 3)
            {
                System.out.print ( n + " + ");
            }

            else
            {
                System.out.print ( n + " = ");
            }
             
            //System.out.println(n + " + " + sum + " = ");
        }

        System.out.println(sum);
    }
}
