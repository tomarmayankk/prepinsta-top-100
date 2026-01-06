package Arrays;
//java program to find the smallest and largest element in an array
public class SmallAndLarge {
    public static void main(String[] args){
        int[] arr = {12, 45, 7, 23, 89, 34};
        
        int largest = arr[0];
        int smallest = arr[0];
        
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
            if(arr[i] < smallest){
                smallest = arr[i];
            }
        }
        
        System.out.println("The largest element in the array is: " + largest);
        System.out.println("The smallest element in the array is: " + smallest);
    }
}
