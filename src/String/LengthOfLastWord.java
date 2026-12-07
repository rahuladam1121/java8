package String;

public class LengthOfLastWord {

    public static void main(String[] args) {

        String s = "   fly me   to   the       moon       ";
        System.out.println(checkLengthOfLastWord(s));
    }

    private static int checkLengthOfLastWord(String s) {

        s = s.trim();
        System.out.println(s);
        int lastSpaceIndex = s.lastIndexOf(" ");
        return s.length() - lastSpaceIndex - 1;
    }
}
