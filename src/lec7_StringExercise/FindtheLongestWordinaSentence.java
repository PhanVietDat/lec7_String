package lec7_StringExercise;
import java.util.Scanner;
public class FindtheLongestWordinaSentence {
    public static String findLongestWord(String sentence) {
        String[] words = sentence.split(" ");
        String longest = words[0];
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String sentence = scanner.nextLine();
        String longestWord = findLongestWord(sentence);
        System.out.println("The longest word: " + longestWord);
    }
}
    

