package Java_Coding_Test;

/*
Write a Java program to count the total number of characters
 in a given string (excluding spaces).
*/
import java.util.Scanner;

public class Count_Characters_String {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String string = scanner.nextLine();
        int count = 0;

        for (int i = 0; i < string.length(); i++) {
            if(string.charAt(i) != ' ') {
                count++;
            }
            System.out.println("Total characters: " + count);
        }
        scanner.close();
    }
}
