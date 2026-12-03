import java.util.InputMismatchException;
import java.util.Scanner;

public class midtermtask {
    static Scanner sc = new Scanner(System.in);

    
    public static int addRangeOfNumbers(int start, int end) {
        if (start > end) {
            return 0;
        }
        return start + addRangeOfNumbers(start + 1, end);
    }

    public static void main(String[] args) {
        try {
            System.out.print("Enter Start Number: ");
            int a = sc.nextInt();
            System.out.print("Enter Ending Number: ");
            int b = sc.nextInt();

            

            int sum = addRangeOfNumbers(a, b);
            System.out.println("The sum of the numbers between " + a + " and " + b + " is: " + sum);
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter valid numbers.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            sc.close();
        }
    } 
} 