import java.util.Scanner;

class Lucky_Seven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNext()) {
            String s = sc.next();
            System.out.println(s.charAt(6));
        }
        sc.close();
    }
}