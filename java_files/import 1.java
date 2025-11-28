import java.util.Scanner;

public class ArrayOperations {

    static void printArray(int[] a) {
        for (int i = 0; i < a.length; i++)
            System.out.println("Index " + i + ": " + a[i]);
    }

    static int linearSearch(int[] a, int key) {
        for (int i = 0; i < a.length; i++)
            if (a[i] == key) return i;
        return -1;
    }

    static void bubbleSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++)
            for (int j = 0; j < a.length - i - 1; j++)
                if (a[j] > a[j + 1]) {
                    int t = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = t;
                }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter count: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter values:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        printArray(arr);

        System.out.print("Search: ");
        int key = sc.nextInt();
        int pos = linearSearch(arr, key);
        System.out.println(pos != -1 ? "Found at " + pos : "Not Found");

        bubbleSort(arr);
        System.out.println("Sorted:");
        printArray(arr);

        String[] names = {"Rahul", "Sneha", "Meera"};
        for (String s : names) System.out.println(s);

        int[][] matrix = {{10, 20}, {30, 40}, {50, 60}};
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++)
                System.out.print(matrix[i][j] + " ");
            System.out.println();
        }
    }
}
