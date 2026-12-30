/*
Name: Monan Paul
Date: 10/01/2026
Description: element of a matrix is said to be “Saddle Point” if it is the strictly largest element (max) 
Instructor: Dr. Ranrang Feng
 */

import java.util.Scanner;

public class Q3 
{
    public static void main(String[] args) 
    {
        Scanner userInput = new Scanner(System.in);

        //ask user for the matrix rows and columns
        System.out.println("Please enter the number of rows in the matrix:");
        int r = userInput.nextInt();

        System.out.println("Please enter the number of columns in the matrix:");
        int c = userInput.nextInt();

        int[][] matrix = new int[r][c];

        //fill the matrix

        for ( int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                System.out.println("Please enter the element for row " + (i + 1) + " and column " + (j + 1) + ":");
                matrix[i][j] = userInput.nextInt();
            }
        }

        //ask user to enter the elements of the matrix
        boolean isSaddlePoint = false;
        for (int i = 0; i < r; i++)
        {
            for ( int j = 0; j < c; j++)
            {
                

                //check if there's saddle points

                if (isSaddlePoint(matrix, i, j)) 
                {
                    System.out.println("Saddle point has been spotted at row " + (i + 1) + " and column " + (j + 1) + ": " + matrix[i][j]);
                    isSaddlePoint = true;
                }
            }
        
           //if no saddle point is found
            if (!isSaddlePoint) 
            {
                System.out.println("Unfortunatley, No saddle point has been spotted in the matrix.");
            }

            
        }

        

        //ask user for the matrix rows and columns
           // System.out.println("Please enter the number of rows in the matrix:");
          //  int r = userInput.nextInt();

          //  System.out.println("Please enter the number of columns in the matrix:");
          //  int c = userInput.nextInt();

          //  int[][] matrix = new int[r][c];

            //ask user to enter the elements of the matrix
          //  boolean isSaddlePoint = false;
            for (int i = 0; i < r; i++)
            {
                for ( int j = 0; j < c; j++)
                {
                    System.out.println("Please enter the element for row " + (i + 1) + " and column " + (j + 1) + ":");
                    matrix[i][j] = userInput.nextInt();

                    //check if there's saddle points

                    if (isSaddlePoint(matrix, i, j)) 
                    {
                        System.out.println("Saddle point has been spotted at row " + (i + 1) + " and column " + (j + 1) + ": " + matrix[i][j]);
                        isSaddlePoint = true;
                    }
                }
            }

          
            
    
    }

    //returns true if matrix[r][c] is largest in its row and smallest in its column
    public static boolean isSaddlePoint(int[][] matrix, int r, int c) 
    {
        int element = matrix[r][c];

        //check if element is the largest in its row
        for (int j = 0; j < matrix[r].length; j++) 
        {
            if (matrix[r][j] > element) 
            {
                return false;
            }
        }
        
        //check if element is the smallest in its column
        for (int i = 0; i < matrix.length; i++) 
        {
            if (matrix[i][c] < element) 
            {
                return false;
            }
        }
        return true;

       
    }

}
