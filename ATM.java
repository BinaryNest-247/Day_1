import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int withdraw = sc.nextInt();
            double balance = sc.nextDouble();
            
            // Check both conditions: multiple of 5 and enough balance including 0.50 fee
            if (withdraw % 5 == 0 && (withdraw + 0.50) <= balance) {
                balance = balance - withdraw - 0.50;
            }
            
            // Print the final balance rounded to 2 decimal places
            System.out.printf("%.2f%n", balance);
        }
        
        sc.close();
    }
}
