package String;

public class CheckIfStringIsPrefixOfArray {

    public static void main(String[] args) {

        String s = "iloveleetcode";
        String[] words = {"i","love","leetcode","apples"};
        System.out.println(validatePrefix(s,words));
    }

    private static boolean validatePrefix(String s, String[] words) {

        StringBuilder res = new StringBuilder ("");
        for (String word : words) {
            res.append (word);
            if (s.equals (res.toString()))
                return true;
            if (s.indexOf (res.toString()) == -1)
                return false;
        }
        return false;
    }
}
