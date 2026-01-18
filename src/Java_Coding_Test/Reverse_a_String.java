package Java_Coding_Test;

import java.util.Scanner;

/*
Write a Java program to reverse a given string using a loop.
*/
public class Reverse_a_String {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter a string");
        String string = scanner.nextLine();
        string=string.toLowerCase();
        String reverse="";
        for (int i=string.length()-1;i>=0;i--) {
            reverse=reverse+string.charAt(i);
        }
        System.out.println(reverse);
    }
}
