package String;

public class MinimumMovesToConvertSting {
    public static void main(String[] args) {

        String s = "OOOX";
        System.out.println(calculateMoves(s));
    }

    private static int calculateMoves(String s) {

        int moves = 0;
        int i = 0;

        while (i < s.length()) {
            if (s.charAt(i) == 'X') {
                moves++; // Make a move to convert 'XXX' to 'OOO'
                i += 3; // Skip the next two characters since they are converted
            } else {
                i++; // Move to the next character
            }
        }

        return moves;

    }
}
