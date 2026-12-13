import java.util.Scanner;
public class formula{
    static long p,q;
    static long calls = 0;
    public static long G(int n){
        calls++;
        if(n == 0){
            return p;
        }
        if(n == 1){
            return q;
        }
        return G(n-1)+G(n-2);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
         p = sc.nextLong();
         q = sc.nextLong();
        int n = sc.nextInt();
        long result = G(n);
        System.out.println(result + "(calls:" + calls + ")");

    }

}