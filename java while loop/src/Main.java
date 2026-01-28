import java.util.Scanner;


public class Main {
    public static void main(String[] args) {


        System.out.println("question 1");


        // Question 1: Print numbers 1 to 10
        int i = 1;
        while (i <= 10) {
            System.out.println(i);
            i++;
        }


        System.out.println("next question 2");


        // Question 2: Print numbers 10 to 1
        i = 10;
        while (i >= 1) {
            System.out.println(i);
            i--;
        }


        System.out.println("next question 3");


        // Question 3: Print even numbers from 2 to 20
        i = 2;
        while (i <= 20) {
            System.out.println(i);
            i += 2;
        }


        System.out.println("next question 4");


        // Question 4: Print odd numbers from 1 to 19
        i = 1;
        while (i <= 19) {
            System.out.println(i);
            i += 2;
        }


        System.out.println("next question 5");


        // Question 5: Print name 5 times
        i = 1;
        while (i <= 5) {
            System.out.println("Krish");
            i++;
        }


        System.out.println("next question 6");


        // Question 6: Calculate and print the sum from 1 to 10
        int sum = 0;
        i = 1;
        while (i <= 10) {
            sum += i;
            i++;
        }
        System.out.println("sum = " + sum);


        System.out.println("next question 7");


        // Question 7: Keep asking for a number until user enters 0


        System.out.println("next question 7");


// Question 7: Type 0 once to continue
        Scanner input = new Scanner(System.in);
        int num;


        System.out.print("Type 0 to continue: ");
        num = input.nextInt();


        while (num != 0) {
            System.out.print("Type 0 to continue: ");
            num = input.nextInt();
        }


        System.out.println("next question 8");


        // Question 8: Keep asking for password until "admin"
        String password = "";


        while (!password.equals("admin")) {
            System.out.print("Enter password: ");
            password = input.next();
        }


        System.out.println("next question 9");


        // Question 9: Count how many numbers the user enters until 0
        int count = 0;
        num = 1;


        while (num != 0) {
            System.out.print("Enter a number (0 to stop): ");
            num = input.nextInt();
            if (num != 0) {
                count++;
            }
        }


        System.out.println("You entered " + count + " numbers");

        // Question 10: Write a whileloop that asks the user to enter test scores and stops when they enter -1.

        int test = 0;
        int coun = 0;

        while (test != -1) {
            System.out.print("Enter a test score (-1 to stop): ");
            test = input.nextInt();

            if (test != -1) {
                coun++;


            }
        }


        // Question 11: Write a whileloop that prints the multiplication table of 5(5 × 1 to 5 × 10).
        i = 1;
        while (i <= 10) {
            System.out.println("5 x " + i + " = " + (5 * i));
            i++;
        }
        

        // Question 12: Find the largest number entered (stop when 0 is entered)
        int largest = 0;
        num = -1;


        while (num != 0) {
            System.out.print("Enter a number (0 to stop): ");
            num = input.nextInt();


            if (num > largest) {
                largest = num;
            }
        }


        System.out.println("Largest number entered: " + largest);

    }
}







