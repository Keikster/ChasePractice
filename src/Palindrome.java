import java.util.Scanner;

public class Palindrome {
    public static boolean isPalindrome (String s) {
        s = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
         String reversedStr = new StringBuilder(s).reverse().toString();

         return s.equals(reversedStr);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your word: ");

        String input = scanner.nextLine();
        boolean result = isPalindrome(input);

        if (result) {
            System.out.println("Its a palindrome!");
        } else {
            System.out.println("It's not a palindrome :(");
        }
    }
}

//public class Palindrome {
//    public static boolean isPalidrome(String s) {
//        s = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
//
//        String reverseStr = new StringBuilder(s).reverse().toString();
//        return reverseStr.equals(s);
//    }
//
//    public static void main(String[] args) {
//        Scanner scanner  = new Scanner(System.in);
//
//        System.out.println("Enter a word or phrase");
//        String input = scanner.nextLine();
//
//        boolean result = isPalidrome(input);
//
//        if (result) {
//            System.out.println("It's a palidrome.");
//        } else {
//            System.out.println("This is not a palindrome :( ");
//        }
//        scanner.close();
//    }
//}
