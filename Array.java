import java.util.Scanner;

public class Array {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int larg = Integer.MIN_VALUE;
        int second_Largest = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            if (arr[i] > larg) {
                second_Largest = larg;
                larg = arr[i];
            }
                else if (arr[i] > second_Largest && arr[i] != larg) {
                second_Largest = arr[i];
            }
        }
        System.out.println("Second Largest: " + second_Largest);
    }
}
