package Basics;
//java program to calculate the sum of numbers in a given range
public class SumOfRange {
    public static void main(String args[]){
        int start = 1;
        int end = 10;
        int sum = 0;
        for(int i = start; i <= end; i++){
            sum += i;
        }
        System.out.println("The sum of numbers from " + start + " to " + end + " is: " + sum);
    }
}
