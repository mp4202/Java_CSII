import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;


public class Store 

{
    private static Scanner userInput = new Scanner(System.in);

    //implemented for shopping cart functionality
    private static ArrayList<String> cart = new ArrayList<>();
    private static ArrayList<Double> price = new ArrayList<>();

    private static ArrayList<catalogItem> books = new ArrayList<>();
    private static ArrayList<catalogItem> audioBooks = new ArrayList<>();
    private static ArrayList<catalogItem> dvds = new ArrayList<>();

    //audio book discount
    private static final double audioBookDiscount = 0.10;

    //tax rate
    private static final double taxRate = 0.0825;

    public Store() 
    {
        // user input for selecting options
        // static double total = 0;
        loadInventory();

        //calling bubble sort for Books from low to high

        for ( int i = 0 ; i < books.size() -1 ; i++)
        {
            for ( int j = 0; j < books.size() - i - 1; j++)
            {
                if (books.get(j).getThePrice() > books.get ( j + 1).getThePrice())
                {
                    catalogItem temp = books.get(j);
                    books.set(j, books.get(j + 1));
                    books.set(j + 1, temp);
                }
            }
        }

        //calling bubble sort for DVDs from low to high
        for ( int i = 0 ; i < dvds.size() -1 ; i++)
        {
            for ( int j = 0; j < dvds.size() - i - 1; j++)
            {
                if (dvds.get(j).getThePrice() > dvds.get ( j + 1).getThePrice())
                {
                    catalogItem temp = dvds.get(j);
                    dvds.set(j, dvds.get(j + 1));
                    dvds.set(j + 1, temp);
                }
            }
        }
    }

        //declaring menuRun
        public void menuRun()
        {
            int option;

        do {
            option = userOptions();

            // using switch case to handle user options, user would be able to choose
            // different choices
            switch (option) {
                case 1:
                    browseBooksInventory(); // browse books inventory
                    break;

                case 2:
                    browseDVDsInventory(); // browse DVDs inventory
                    break;

                case 3:
                    // Add a Book to the cart
                    getBookInventoryNumbers();
                    break;

                case 4:
                    // Add a DVD to the cart
                    getDVDInventoryNumbers();
                    break;

                case 5:
                    // View the cart
                    viewTheCart();
                    break;

                case 6:
                    // Checkout
                    checkOut();
                    break;

                case 7:
                    // Cancel Order
                    cancelOrder();
                    break;


                case 9:
                    // Exit
                    exit();
                    break;
                
             

                // this will handle any invalid input from the user
                default:
                    System.out.println("Invalid option. Please try again between (1-7, 9)");
                    break;
            }

            if (option != 9)
            {
                pause();
            }
            //    pause();

        } while (option != 9);

        // close the scanner
        // userInput.close();

    }


    //loading the inventory of books and DVDs

    public static void loadInventory() 
    {
        // Initialize the inventory of books and DVDs here

        books.add(new Book ("Perl", 25.00, "Larry Wall", 1001));
        books.add(new Book ("Intro to Java", 45.99, "John Doe", 1002));
        books.add(new Book ("C#", 20.00, "Jane Smith", 1003));
        books.add(new Book ("Intro to C", 28.00, "Alice Johnson", 1004));
        books.add(new Book ("Python", 22.00, "Bob Brown", 1005));
       
        audioBooks.add (new audioBook("The Great Gatsby", 10.00, "F. Scott Fitzgerald", 3001,4.5));
        audioBooks.add (new audioBook("1984", 12.00, "George Orwell", 3002,4.0));
        audioBooks.add (new audioBook("To Kill a Mockingbird", 15.00, "Harper Lee", 3003,4.8));
        audioBooks.add (new audioBook("Brave New World", 13.00, "Aldous Huxley", 3004,4.2));
        audioBooks.add (new audioBook("Fahrenheit 451", 11.00, "Ray Bradbury", 3005,4.6));
       

        dvds.add(new DVD("The Goonies", 5.00, "Steven Spielberg", 1985,2001));
        dvds.add(new DVD("The Hunger Games Trilogy", 7.99, "Gary Ross", 2012,2002));
        dvds.add(new DVD("Interstellar", 24.99, "Christopher Nolan", 2014,2003));
        dvds.add(new DVD("Warner Home Video", 10.99, "Warner Bros", 2004,2004));
        dvds.add(new DVD("Pulp Fiction", 14.99, "Quentin Tarantino", 1994,2005));
    }
    public static int userOptions() 
    {
       // Scanner userInput = new Scanner(System.in);

        System.out.println("**** Welcome to the Comet Books and DVDs Store ****");

        System.out.println("Please feel free to choose following these options");
        System.out.println(" 1 - Browse books inventory (price low to high)");
        System.out.println(" 2 - Browse DVDs inventory (price low to high)");
        System.out.println(" 3 - Add a Book to the cart");
        System.out.println(" 4 - Add a DVD to the cart");
        System.out.println(" 5- View the cart");
        System.out.println(" 6 - Checkout");
        System.out.println(" 7 - Cancel Order");
        //System.out.println(" 8 - Add an audio book to the cart");
        System.out.println(" 9 - Exit");

        // prompt the user to enter their choice
        System.out.print("Please enter your choice: ");
        int choice = userInput.nextInt();
        return choice;
    }

    //prints the showList

   

    // option 1

    public static void browseBooksInventory() 
    {

        System.out.println("Inventory Numbers           Books                     Prices");
        System.out.println("------------------------------------------------------------");
        System.out.println("1                            C#                         $20.00");
        System.out.println("2                            Python                     $22.00");
        System.out.println("3                            Perl                       $25.00");
        System.out.println("4                            Intro to C                 $28.00");
        System.out.println("5                            Intro to Java              $45.99");

        System.out.println("Inventory Numbers           Audio Books                 Prices");
        System.out.println("------------------------------------------------------------");
        System.out.println("1                            The Great Gatsby             $10.00");
        System.out.println("2                            1984                         $12.00");
        System.out.println("3                            To Kill a Mockingbird        $15.00");
        System.out.println("4                            Brave New World              $13.00");
        System.out.println("5                            Fahrenheit 451               $11.00");

    }

    // option 2

    public static void browseDVDsInventory() 
    {
        System.out.println("Inventory Numbers           DVDs                       Prices");
        System.out.println("--------------------------------------------------------------");
        System.out.println("1                            The Goonies                $5.00");
        System.out.println("2                            The Hunger Games Trilogy   $7.99");
        System.out.println("3                            Warner Home Video          $10.99");
        System.out.println("4                            Pulp Fiction               $14.99");
        System.out.println("5                            Interstellar               $24.99");
    }

    // option 3

        // option 3: add a book or an audiobook to the cart

    public static void getBookInventoryNumbers() 
    {
        browseBooksInventory();

        // ask user which kind they want
        System.out.print("Would you like to purchase a book or an audiobook? (book/audiobook): ");
        String response = userInput.next();

        if (response.equalsIgnoreCase("book"))
        {
            System.out.print("Please enter the inventory number of the book you want to add: ");
            int inventoryNumber = userInput.nextInt();

            // make sure the number is on the list
            if (inventoryNumber < 1 || inventoryNumber > books.size())
            {
                System.out.println("That inventory number does not exist.\n");
                return;
            }

            catalogItem item = books.get(inventoryNumber - 1);
            cart.add(item.getTheTitle());
            price.add(item.getThePrice());
            System.out.println(item.getTheTitle() + " has been successfully added to the cart.\n");
        } 
        else if (response.equalsIgnoreCase("audiobook"))
        {
            // show the audiobooks (prices already include the 10% discount)
            System.out.println("Inventory Numbers           Audio Books                Prices");
            System.out.println("--------------------------------------------------------------");
            for (int i = 0; i < audioBooks.size(); i++)
            {
                System.out.println((i + 1) + "                            " + audioBooks.get(i).getTheTitle()
                        + "           $" + audioBooks.get(i).getThePrice());
            }

            System.out.print("Please enter the inventory number of the audiobook you want to add: ");
            int inventoryNumber = userInput.nextInt();

            // make sure the number is on the list
            if (inventoryNumber < 1 || inventoryNumber > audioBooks.size())
            {
                System.out.println("That inventory number does not exist.\n");
                return;
            }

            catalogItem item = audioBooks.get(inventoryNumber - 1);
            cart.add(item.getTheTitle() + " (audiobook)");
            price.add(item.getThePrice());   // already 10% off, from audioBook.java
            System.out.println(item.getTheTitle() + " has been successfully added to the cart.\n");
        }
        else 
        {
            System.out.println("No worries. Have an amazing day!");
        }
    }
    // option 4

    

    public static void getDVDInventoryNumbers() 
    {
        browseDVDsInventory();

        System.out.print("Please enter the inventory number of the DVD you want to add: ");
        int inventoryNumber = userInput.nextInt();

        // make sure the number is on the list
        if (inventoryNumber < 1 || inventoryNumber > dvds.size())
        {
            System.out.println("That inventory number does not exist.\n");
            return;
        }

        catalogItem item = dvds.get(inventoryNumber - 1);
        cart.add(item.getTheTitle());
        price.add(item.getThePrice());
        System.out.println(item.getTheTitle() + " has been successfully added to the cart.\n");
    }

    // getting the total # of items in the cart and their prices

        public static double getTotal() 
    {
        double total = 0;
        System.out.println(" Items             Prices");
        System.out.println("--------------------------------------------------------------");

        // display the items and their prices in the cart
        for (int i = 0; i < cart.size(); i++) 
        {
            System.out.println(cart.get(i) + "             $" + price.get(i));
        }

        // calculate the total using enhanced for loop
        // (audio book prices already have the 10% discount from getThePrice())
        for (double p : price) 
        {
            total += p;
        }

        double finalTotal = total * (1 + taxRate); // adding 8.25% tax
        System.out.println("--------------------------------------------------------------");
        System.out.println("Total with tax: $" + Math.round(finalTotal * 100) / 100.0);
        return finalTotal;
    }

    // Option 5: view the cart

    public static void viewTheCart() 
    {
        // check if the cart if empty

        //adding cart


        if (cart.isEmpty()) 
        {
            System.out.println("Your cart is currently empty.\n");

        }

        else 
        {
            getTotal();
        }
    }

    // Option 6: declaring checkout

    public static void checkOut() 
    {
      
        // check if the cart is empty
        if (cart.isEmpty()) 
        {
            System.out.println("Your cart is currently empty. Unfortunately, we cannot proceed with checkout.");
        } 
        else 
        {
            System.out.println("Proceeding with checkout...");
            getTotal();
            cart.clear();
            price.clear();
        }

    }

    // option 7: cancel the order

    public static void cancelOrder() 
    {
        cart.clear();
        price.clear();
        System.out.println("Your order has successfully been canceled.");
    }


    // option 9: exit

    public static void exit() 
    {
        System.out.println("Exiting the program. Have a great day!");
    }

    // pause

    public static void pause()
    {
       System.out.println("Press Enter to continue...");
       userInput.nextLine();
       userInput.nextLine(); // wait for user to press enter
    }
}
