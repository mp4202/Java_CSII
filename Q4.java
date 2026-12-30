/*
Name: Monan Paul
Date: 10/02/2026
Description: program that ask the user to input any matrix (size of matrix, and all elements in matrix), and
output any saddle point(s) in the matrix (output the value and position of the saddle points). 
Instructor: Dr. Ranrang Feng
 */

import java.util.*;

public class Q4 
{
    public static void main(String[] args) 
    {
      char[][] board =
      {
        {
          'X', 'O', 'X'
        },
        {
          'O', 'X', 'O'
        },
        {
          'X', 'O', 'X'
        }
      };

      printBoard(board);

      char champ = ' ';  

      //check rows

      for ( int r = 0; r < 3; r++)
      {

        if (  checkRow(board, r) )
        {
         champ = board[r][0];
        }
      }

      //check columns
      for ( int c = 0; c < 3; c++)
      {

        if (  checkColumn(board, c) )
        {

          champ = board[0][c];
        }
      }

      //check diagonals
      if ( checkDiagonal(board) )
      {

        champ = board[1][1];
      }

      //declaring result
      if (champ != ' ')

      {
        System.out.println("Winner is : " + champ);

      }
      else

      {
        System.out.println("Unfortunately, no winner found.");
      }

    }

    //printboard with 2D array
    public static void printBoard(char[][] matrix) 
    {
        for (int i = 0; i < matrix.length; i++) 
        {
            for (int j = 0; j < matrix[i].length; j++) 
            {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    //checkRow for char Board

    public static boolean checkRow(char[][] board, int r) 
    {
        return board[r][0] == board [r][1] && board[r][1] == board[r][2];
    }

    //checkColumn for char Board

    public static boolean checkColumn(char[][] board, int c) 
    {
        return board[0][c] == board[1][c] && board[1][c] == board[2][c];
    }

    //checkDiagonal for char Board
    public static boolean checkDiagonal(char[][] board) 
    {
        return (board[ 0][0] == board[1][ 1] && board[1 ][1] == board  [2][2])  || 
        
        (board[ 0][2] == board[1][1] && board[1][1] == board[2][0]);
    }
}
