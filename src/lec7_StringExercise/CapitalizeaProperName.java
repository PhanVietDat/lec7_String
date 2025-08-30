package lec7_StringExercise;
import java.util.Scanner;
public class CapitalizeaProperName {
    public static String normalize(String fullName) {
        String[] words = fullName.trim().split("\\s+");
        StringBuilder normalized = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            String formatted = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();

            normalized.append(formatted);

            if (i < words.length - 1) {
                normalized.append(" ");
            }
        }
        return normalized.toString();
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter full name : ");
        String name = scanner.nextLine();
        String result = normalize(name);
        System.out.println("Name after normalization: " + result);
    }
}

 

    

