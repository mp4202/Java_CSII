/* 

Name: Monan Paul
Date: 9/13/2026
Instructor: Dr. Ranrang Feng
Description: a java program to collect datas

*/ 
import java.util.Scanner;

public class Q4 
{
    
    public static void main(String[] args)
    {
        //ask the user questions and store the answers

        Scanner userQuestions = new Scanner (System.in);

        //1974 questions
        System.out.println("Enter the distance Diana Nyad swam in 1974: ");
        String miles1974 = userQuestions.nextLine();
        System.out.println("How many hours did it take Nyad to swim the distance?");
        String hours1974 = userQuestions.nextLine();

        //1975 questions
        System.out.println("Enter the distance Nyad swam in 1975:");
        String miles1975 = userQuestions.nextLine();
        System.out.println("How many hours did it take Nyad to swim the distance?");
        String hours1975 = userQuestions.nextLine();

        //1978 questions
        System.out.println("Enter the distance Nyad swam in 1978:");
        String miles1978 = userQuestions.nextLine();
        System.out.println("How many hours did it take Nyad to swim the distance?");
        String hours1978 = userQuestions.nextLine();

        //1979 questions 
        System.out.println("Enter the distance Nyad swam in 1979:");
        String miles1979 = userQuestions.nextLine();
        System.out.println("How many hours did it take Nyad to swim the distance?");
        String hours1979 = userQuestions.nextLine();

        //2013 questions
        System.out.println("Enter the distance Nyad swam in 2013:");
        String miles2013 = userQuestions.nextLine();
        System.out.println("How many hours did it take Nyad to swim the distance?");
        String hours2013 = userQuestions.nextLine();

        //closing the scanner
        userQuestions.close();

        //displaying the results

        System.out.println("+-----------------------------------------------------------------+");
        System.out.println(" | Year | Distance (miles) | Time (hours) | Speed (miles/hour) | ");
        System.out.println("+-----------------------------------------------------------------+");

        //calculting the speed and displaying the results in a tabular format
        System.out.println(" | 1974 | " + miles1974 + " | " + hours1974 + " | " +  (Double.parseDouble(miles1974) / Double.parseDouble(hours1974)) + " | ");
        System.out.println(" | 1975 | " + miles1975 + " | " + hours1975 + " | " + (Double.parseDouble(miles1975) / Double.parseDouble(hours1975)) + " | ");
        System.out.println(" | 1978 | " + miles1978 + " | " + hours1978 + " | " + (Double.parseDouble(miles1978) / Double.parseDouble(hours1978)) + " | ");
        System.out.println(" | 1979 | " + miles1979 + " | " + hours1979 + " | " + (Double.parseDouble(miles1979) / Double.parseDouble(hours1979)) + " | ");
        System.out.println(" | 2013 | " + miles2013 + " | " + hours2013 + " | " + (Double.parseDouble(miles2013) / Double.parseDouble(hours2013)) + " | ");

        //calculating average speed
        System.out.println("Diana Nyad's average speed is: " + 
        ((Double.parseDouble(miles1974) / Double.parseDouble(hours1974)) + 
        (Double.parseDouble(miles1975) / Double.parseDouble(hours1975)) + 
        (Double.parseDouble(miles1978) / Double.parseDouble(hours1978)) + 
        (Double.parseDouble(miles1979) / Double.parseDouble(hours1979)) + 
        (Double.parseDouble(miles2013) / Double.parseDouble(hours2013))) / 5 + 
        " miles/hour");
    }
}
    