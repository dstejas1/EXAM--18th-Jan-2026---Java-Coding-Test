package Java_Coding_Test;
/*
Write a Java program to check whether the length of a
given string is greater than 10 or not and print the result.
*/
import java.util.Scanner;

public class Check_String_Length {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String string = input.next();

        if (string.length()>10){
            System.out.println("String: "+string+" is longer than 10 characters");
        }
        else{
            System.out.println(string + "is lesser  than 10 characters");
        }
    }
}
