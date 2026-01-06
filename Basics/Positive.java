package Basics;
import java.util.Scanner;
class Positive{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int number = sc.nextInt();
        if(number > 0){
            System.out.println("The number is positive");
        }else if(number == 0){
            System.out.println("The number is zero");
        }
        else{
            System.out.println("The number is not positive");
        }
        sc.close();
    }
}