import java.util.Scanner;

public class Valid{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int t = sc.nextInt(); // Number of test cases
            
            while (t-- > 0) {
                int a = sc.nextInt();
                int b = sc.nextInt();
                int c = sc.nextInt();
                
                // Check if the sum of angles is 180 (and angles are positive)
                if (a > 0 && b > 0 && c > 0 && (a + b + c == 180)) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }
        }
        sc.close();
    }
}
