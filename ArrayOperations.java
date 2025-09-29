//// sorting logic branch
 
import java.util.Scanner;

public class ArrayOperations {
 //array operations branch
    
    // Method to sort array using Bubble Sort
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {
                if (arr[j] > arr[j+1]) {
                    // swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    // Method to find second smallest and second largest
    public static void findSecondElements(int[] arr) {
        int n = arr.length;
        if (n < 2) {
            System.out.println("Array must have at least two elements.");
            return;
        }

        // After sorting, second smallest = arr[1], second largest = arr[n-2]
        System.out.println("Second Smallest: " + arr[1]);
        System.out.println("Second Largest: " + arr[n-2]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Enter 5 different numbers:");
        for (int i = 0; i < 5; i++) {
            numbers[i] = sc.nextInt();
        }

        // Sort the array
        bubbleSort(numbers);

        // Display sorted array
        System.out.print("Sorted Array: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Find and display results
        findSecondElements(numbers);
        
        sc.close();
    }
}


