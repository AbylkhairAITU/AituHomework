import java.util.Scanner;

public class Mod{
    public static long mod1(long a, long n, long m){
        if(n == 0){
            return 1 % m;
        }
        return (a % m) * mod1(a, n-1, m) % m;
    }
    public static long mod2(long a, long n, long m){
        if(n == 0){
            return 1 % m;
        }
        long half = mod2(a, n/2, m);
        long result = half * half % m;
        if ( n % 2 == 1){
            result = result * (a % m) % m;
        }
        return result;

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();
        System.out.println(mod1(a, n, m));
        System.out.println(mod2(a, n, m));
        sc.close();
    }
}