package Java_Coding_Test;
/*
Write a Java program to convert a given string into uppercase and print the result.
*/
import java.util.Scanner;

public class String_to_Uppercase {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter a string");
        String string =  scanner.nextLine();
        System.out.println("Uppercase: "+string.toUpperCase());
    }
}
