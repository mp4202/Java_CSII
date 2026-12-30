/*
Name: Monan Paul
Date: 10/01/2026
Description: This program is designed to do metric conversions
Instructor: Dr. Ranrang Feng
 */

import java.util.Scanner;

public class Q1
{
    public static void main(String[] args)
    {
        Scanner askUser = new Scanner(System.in);

        //welcome user
        System.out.println("Hello, Welcome to the Metric Conversion Program");

         
        //inform user about options
        System.out.println("Please choose an option for metric conversion:");
        System.out.println("1. Fahrenheit to Celsius or Celsius to Fahrenheit");
        System.out.println("2. Pound to Kilogram or Kilogram to Pound");
        System.out.println("3. inches to centimeter or centimeter to inches");
        System.out.println("4. mph to kph or kph to mph");
        System.out.println("5. Exit");

        //get user choice

        int userChoice = askUser.nextInt();

        if (userChoice == 1)
        {
            
            
            
            System.out.println("Please enter temperature in Fahrenheit:");
            double fahrenheit = askUser.nextDouble();
            double celsius = (fahrenheit - 32) * 5 / 9;
            System.out.println("Temperature in Celsius: " + celsius);
            

            //ask user if they want to continue

            System.out.println(" would you like to continue? (yes/no)");
            String continueChoice = askUser.next();

            if (continueChoice.equalsIgnoreCase("yes"))
            {
                System.out.println("You chose to continue.");
                //inform user about options
                main(args);
            }
            if (continueChoice.equalsIgnoreCase("no"))
            {
                System.out.println("Thank you for using the converter! Have an wonderful day!");
                return;
            }

        }

        if (userChoice == 2)
        {
            
            System.out.println("Please enter weight in Pounds:");
            double pounds = askUser.nextDouble();
            double kg = pounds * 0.453592;
            System.out.println("Weight in Kilograms: " + kg);
          
        
            //ask user if they want to continue

            System.out.println("Would you like to continue? (yes/no)");
            String continueChoice = askUser.next();

            if (continueChoice.equalsIgnoreCase("yes"))
            {
                System.out.println("You chose to continue.");
                //inform user about options
                main(args);
            }
            if (continueChoice.equalsIgnoreCase("no"))
            {
                System.out.println("Thank you for using the converter! Have an wonderful day!");
                return;
            }
        }

        if (userChoice == 3)
        {
            
            System.out.println("Please enter distance in inches:");
            double inches = askUser.nextDouble();
            double cm = inches * 2.54;
            System.out.println("Distance in centimeters: " + cm);
           

            //ask user if they want to continue

            System.out.println("Would you like to continue? (yes/no)");
            String continueChoice = askUser.next();

            if (continueChoice.equalsIgnoreCase("yes"))
            {
                System.out.println("You chose to continue.");
                //inform user about options
                main(args);
            }
            if (continueChoice.equalsIgnoreCase("no"))
            {
                System.out.println("Thank you for using the converter! Have an wonderful day!");
                return;
            }
        }

        if (userChoice == 4)
        {
           
            System.out.println("Please enter speed in mph:");
            double mph = askUser.nextDouble();
            double kmh = mph * 1.60934;
            System.out.println("Speed in km/h: " + kmh);
           
            //ask user if they want to continue

            System.out.println("Would you like to continue? (yes/no)");
            String continueChoice = askUser.next();

            if (continueChoice.equalsIgnoreCase("yes"))
            {
                System.out.println("You chose to continue.");
                //inform user about options
                main(args);
            }
            if (continueChoice.equalsIgnoreCase("no"))
            {
                System.out.println("Thank you for using the converter! Have an wonderful day!");
                return;
            }
        }


        if (userChoice == 5)
        {
            System.out.println( "Thank you for using the converter! Have an wonderful day!");
        }
        
    // closes scanner 
    askUser.close();
     
    }
}