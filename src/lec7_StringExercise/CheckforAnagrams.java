package lec7_StringExercise;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;
public class CheckforAnagrams {
    public static boolean areAnagrams(String str1, String str2) {
        str1 = str1.replaceAll("\\s", "").toLowerCase();
        str2 = str2.replaceAll("\\s", "").toLowerCase();
        if (str1.length() != str2.length()) {
            return false;
        }
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first string: ");
        String s1 = scanner.nextLine();
        System.out.print("Enter the second string: ");
        String s2 = scanner.nextLine();
        if (areAnagrams(s1, s2)) {
            System.out.println(s1 + " va " + s2 + " ís an Anagram.");
        } else {
            System.out.println(s1 + " va " + s2 + " khong phai la Anagram.");
        }
}
}


    

