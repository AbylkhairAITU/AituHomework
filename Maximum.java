import java.util.Scanner;
public class Maximum{
    public static int max(int[] arr, int i){
        if( i == arr.length - 1 ){
            return arr[i];
        }
        int rest = max(arr, i + 1);
        return Math.max(arr[i], rest);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(max(arr,0));

    }
}