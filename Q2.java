/*
Name: Monan Paul
Date: 10/01/2026
Description: program that analyzes the grades of a group of students.
Instructor: Dr. Ranrang Feng
 */

import java.util.Scanner;

public class Q2 
{
    public static void main (String[] args)
    {
        Scanner userInput = new Scanner (System.in);

        //ask for the # of studetns
        System.out.println("Please enter the number of students:");

        int numberofStudents = userInput.nextInt();

        //create an array to store grades of the students
        double[] grades = new double[numberofStudents];

        //ask students grades

        for ( int i = 0; i < numberofStudents; i++)
        {
            System.out.println("Please enter the grade for student " + (i + 1) + ":");
            grades[i] = userInput.nextDouble();
        }

        //calculate and display the average, highest, lowest, and number of passing grades
        System.out.println("Average grade of the class are: " + getAverage(grades));
        System.out.println("Highest grade of the class is: " + getHighest(grades));
        System.out.println("Lowest grade: " + getLowest(grades));
        System.out.println("Number of students' passing grades: " + countPassing(grades));
    }

    //returns average grades

    public static double getAverage(double[] grades)
    {
        double sum = 0;
        
        for (int i = 0; i < grades.length; i++)
        {
            sum += grades[i];
        }
        return sum / grades.length;
    }

    //returns the highest grade
    public static double getHighest(double[] grades)
    {
        double highest = grades[0];
        for (int i = 0; i < grades.length; i++)
        {
            if (grades[i] > highest)
            {
                highest = grades[i];
            }
        }
        return highest;
    }

    //returns the lowest grade
    public static double getLowest(double[] grades)
    {
        double lowest = grades[0];
        for (int i = 0; i < grades.length; i++)
        {
            if (grades[i] < lowest)
            {
                lowest = grades[i];
            }
        }
        return lowest;
    }

    //returns if the grade is passing

    public static int countPassing(double[] grades)
    {
        int c = 0;

        for ( int i = 0; i < grades.length; i++)
        {
            if (grades[i] >= 70) // assuming passing grade is 70 or above
            {
                c++;
            }
        }
        return c;
    }
}
