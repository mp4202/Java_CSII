//Name: Monan Paul
//Date: 9/10/2026
//Instructor: Dr. Ranrang Feng
//Description: Java program to print an American flag on the screen. 

public class flag
{
    public static void main(String[] args)
    {
        //writing loop to print first 9 columns of the flag

        for (int r = 0; r < 9; r++)
        {
            if (r%2 ==0)
            {
                System.out.println(" * * * * * *  ==================================");
            }
            else 
            {
                System.out.println("  * * * * *   ==================================");
            }
        }

        //printing the rest of the rows

        for (int r1 = 0; r1 < 6; r1++)
        {
            System.out.println(" ===============================================");
        }
    }
}