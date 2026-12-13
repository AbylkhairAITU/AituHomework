import java.util.Scanner;

public class Hanoi{
    static int moves = 0;
    public static void hanoi(int n, char from, char to, char via){
        if (n == 0){
            return;
        }
        hanoi(n-1, from, via, to );
        System.out.println("disk " + n + ": " + from + " -> " + to);
        moves++;
        hanoi(n-1, via, to, from);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        hanoi(n, 'A', 'C', 'B');
        System.out.println(moves);
    }
}