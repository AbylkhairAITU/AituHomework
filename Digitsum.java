import java.util.Scanner;
public class Digitsum{
    public static int sum(int n, int b){
        if(n == 0){
            return 0;
        }
        return n % b + sum(n / b, b);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        System.out.println(x);
        System.out.println(sum(x, 10));
        System.out.println(sum(x, 2));
        sc.close();
    }
}
