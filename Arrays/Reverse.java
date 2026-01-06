package Arrays;
//java program to reverse an array
public class Reverse {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};

        System.out.println("Original Array:");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();

        reverseArray(array);

        System.out.println("Reversed Array:");
        for (int num : array) {
            System.out.print(num + " ");
        }
    }
        public static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            // Swap elements at left and right indices
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            // Move towards middle
            left++;
            right--;
        }
    }
}
