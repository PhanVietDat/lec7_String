package lec7_StringExercise;
import java.util.Scanner;
public class CountWordsinaString {
    public static int countWords(String text) {
        text = text.trim();
        if (text.isEmpty()) {
            return 0;
        }
        String[] words = text.split("\\s+");
        return words.length;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter string: ");
        String input = scanner.nextLine();
        int wordCount = countWords(input);
        System.out.println("Number of words in the string: " + wordCount);
    }
}
    

