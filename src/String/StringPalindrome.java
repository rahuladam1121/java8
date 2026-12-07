package String;

public class StringPalindrome {

    public static void main(String[] args) {

        String s = "madam";
        System.out.println(isPalindrome(s));
    }

    private static boolean isPalindrome(String s) {

        StringBuilder sb = new StringBuilder(s).reverse();
        return s.equals(sb.toString());
    }
}
