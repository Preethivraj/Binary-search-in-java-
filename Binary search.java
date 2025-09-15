//To develop a java program for Binary search using array.
import java.util.Scanner;

public class Binary {

    int binarySearch(int array[], int element, int low, int high) {
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (array[mid] == element)
                return mid;

            if (array[mid] < element)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return -1;
    }

    public static void main(String args[]) {
        Binary obj = new Binary();

        // Create a sorted array
        int[] array = { 3, 4, 5, 6, 7, 8, 9 };
        int n = array.length;

        // Get input from user for element to be searched
        Scanner input = new Scanner(System.in);
        System.out.println("Enter element to be searched:");
        int element = input.nextInt();
        input.close();

        // Call the binary search method
        int result = obj.binarySearch(array, element, 0, n - 1);

        if (result == -1)
            System.out.println("Not found");
        else
            System.out.println("Element found at index " + result);
    }
}
