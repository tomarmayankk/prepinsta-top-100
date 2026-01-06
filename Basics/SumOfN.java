package Basics;
//java program to calculate the sum of first N natural numbers
public class SumOfN {
    public static void main(String args[]){
        int N = 10;
        int sum = 0;
        for(int i = 1; i <= N; i++){
            sum += i;
        }
        System.out.println("The sum of first " + N + " natural numbers is: " + sum);
    }
}
