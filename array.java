
import java.util.Scanner;

public class array {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] num = new int[10];

        // Input 10 numbers
        System.out.println("Enter 10 numbers:");

        for (int i = 0; i < 10; i++) {
            num[i] = input.nextInt();
        }

        // Sorting numbers
        for (int i = 0; i < 10; i++) {
            for (int j = i + 1; j < 10; j++) {

                if (num[i] > num[j]) {
                    int temp = num[i];
                    num[i] = num[j];
                    num[j] = temp;
                }
            }
        }

        // Display sorted numbers
        System.out.println("Numbers in Ascending Order:");

        for (int i = 0; i < 10; i++) {
            System.out.print(num[i] + " ");
        }

        input.close();
    }
}
