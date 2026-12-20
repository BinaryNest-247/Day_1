import java.util.Arrays;
import java.util.Scanner;

public class Second_Largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int t = sc.nextInt();
            
            while (t-- > 0) {
                int[] nums = new int[3];
                nums[0] = sc.nextInt();
                nums[1] = sc.nextInt();
                nums[2] = sc.nextInt();
                
                // Sort the array in ascending order
                Arrays.sort(nums);
                
                // The middle element (index 1) is the second largest
                System.out.println(nums[1]);
            }
        }
        sc.close();
    }
}
