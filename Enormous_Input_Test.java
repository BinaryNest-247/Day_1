import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

class Enormous_Input_Test {
    public static void main(String[] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        
        int count = 0;
        
        for (int i = 0; i < n; i++) {
            int t = Integer.parseInt(br.readLine());
            if (t % k == 0) {
                count++;
            }
        }
        
        System.out.println(count);
    }
}
