import java.util.Scanner;

class Number_Mirror {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Read the integer input N
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            // Output the same integer
            System.out.println(n);
        }
        
        scanner.close();
    }
}
