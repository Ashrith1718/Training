//sum of n numnbers
import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int max = 0;

        while (n > max){ {
            int r = n % 10;
            if (r > max){
                max = r;
            }
            n = n / 10;    
        }

        System.out.println(max);
    }
}


