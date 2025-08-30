package lec7_StringExercise;
import java.util.Scanner;
public class ReversetheWordsinaSentence {
    public static String reverseSentence(String sentence) {
        String[] words = sentence.trim().split("\\s+");
        StringBuilder reversed = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i > 0) { 
                reversed.append(" ");
            }
        }
        return reversed.toString();
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter sentece: ");
        String input = scanner.nextLine();
        String result = reverseSentence(input);
        System.out.println("The sentence after the word inversion: " + result);
    }
}

    

