package lec7_StringExercise;
import java.util.Scanner;
public class FormataNumberString {
    public static String addCommas(String number) {
        StringBuilder sb = new StringBuilder(number);
        for (int i = sb.length() - 3; i > 0; i -= 3) {
            sb.insert(i, ",");
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number: ");
        String number = scanner.nextLine();
        String result = addCommas(number);
        System.out.println("The number after adding a comma: " + result);
    }


    
}
