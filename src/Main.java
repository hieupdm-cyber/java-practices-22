import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        int[] arr1 = new int[size];
        int[] arr2 = new int[size];

        System.out.println("Enter the elements of the array 1: ");
        for (int i = 0; i < size; i++) {
            arr1[i] = scanner.nextInt();
        }
        System.out.println("Enter the elements of the array 2: ");
        for (int i = 0; i < size; i++) {
            arr2[i] = scanner.nextInt();
        }

        int[] arr3 = new int[arr1.length + arr2.length];
        for (int i = 0; i < arr1.length; i++) {
            arr3[i] = arr1[i];
        }
        for (int i = 0; i < arr2.length; i++) {
            arr3[i + arr1.length] = arr2[i];
        }

        System.out.println("The combined array is: " + Arrays.toString(arr3));
        scanner.close();
    }
}

// Enter the size of the array: 5
// Enter the elements of the array 1:
// 1
// 5
// 4
// 6
// 7
// Enter the elements of the array 2:
// 1
// 5
// 6
// 3
// 2
// The combined array is: [1, 5, 4, 6, 7, 1, 5, 6, 3, 2]
