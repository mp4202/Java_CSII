/* 

Name: Monan Paul
Date: 9/11/2026
Instructor: Dr. Ranrang Feng
Description: program in Java which take an integer n as input, and then to make such
a pattern like n rows right angle triangle with a number which will repeat a number
in a row.

*/ 

import java.util.Scanner;

public class Q2 
{
    public static void main(String[] args)
    {
        //ask user to enter a number

        Scanner userInput = new Scanner (System.in);
        System.out.print("Please enter a number: ");

        //creating n variable in order to store the user input
        int n = userInput.nextInt();

        //clsoing the scanner
        userInput.close();
        
        //creating a nested loop, so it can print the pattern of the traingle style 

        for ( int r = 0; r < n; r++)
        {
            for ( int c = 0; c <= r; c++)
            {
                System.out.print(r + 1 + " "); //added 1, so it prints the next number and added "" so it can create a space between numbers
            }
            System.out.println();
        }

         
    }
}
