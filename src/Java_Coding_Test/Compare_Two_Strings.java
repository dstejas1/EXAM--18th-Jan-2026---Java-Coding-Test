package Java_Coding_Test;
/*
Write a Java program to compare two strings and
check whether they are equal or not.
*/
import java.util.Scanner;

public class Compare_Two_Strings {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter a first string");
        String string1=scanner.nextLine();
        System.out.println("Enter a second string");
        String string2=scanner.nextLine();

        string1=string1.toUpperCase();
        string2=string2.toUpperCase();

        if (string1.equals(string2))
        {
            System.out.println("The strings are equal");
        }
        else
        {
            System.out.println("The strings are not equal");
        }
    }
}
