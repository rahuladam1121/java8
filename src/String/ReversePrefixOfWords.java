package String;

public class ReversePrefixOfWords {
    public static void main(String[] args) {

        String word ="abcdefd";
        char ch = 'd';
        System.out.println(prefixWord(word,ch));
    }

    private static String prefixWord(String word, char ch) {

        int firstIndex = word.indexOf(ch)+1;
        StringBuilder sb = new StringBuilder();
        sb.append(word.substring(0,firstIndex));
        sb.reverse();
        sb.append(word.substring(firstIndex,word.length()));

        return sb.toString();
    }
}
