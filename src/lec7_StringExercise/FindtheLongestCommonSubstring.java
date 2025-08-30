package lec7_StringExercise;
import java.util.Scanner;
public class FindtheLongestCommonSubstring {
    public static String findLongestCommonSubstring(String s1, String s2) {
        String shorter = s1.length() <= s2.length() ? s1 : s2;
        String longer = s1.length() > s2.length() ? s1 : s2;
        String longest = "";
        for (int i = 0; i < shorter.length(); i++) {
            for (int j = i + 1; j <= shorter.length(); j++) {
                String sub = shorter.substring(i, j);
                if (longer.contains(sub) && sub.length() > longest.length()) {
                    longest = sub;
                }
            }
        }
        return longest;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first string: ");
        String s1 = scanner.nextLine();
        System.out.print("Enter the second string: ");
        String s2 = scanner.nextLine();
        String result = findLongestCommonSubstring(s1, s2);
        if (!result.isEmpty()) {
            System.out.println("Longest common substring: " + result);
        } else {
            System.out.println("There is no common substring.");
        }
    }
}
