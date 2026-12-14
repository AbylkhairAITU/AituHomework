import java.util.Scanner;
public class Binary{
    static int calls = 0;
    public static void generate(String s, int n){
        calls++;
        if (s.length() == n) {
            System.out.print(s + " ");
            return;
        }
        generate(s + "0", n);
        generate(s + "1", n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        generate("", n);
        System.out.println();
        System.out.println("calls: " + calls);
    }
}
