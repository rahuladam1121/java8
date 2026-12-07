package String;

public class NumberOfStringsInSubstring {

    public static void main(String[] args) {

        String[] patterns = {"a","abc","bc","d"};
        String word = "abc";
        System.out.println(checkSubstring(patterns,word));
    }

    private static int checkSubstring(String[] patterns, String word) {

        int count = 0;
        for(String str: patterns){
            if(word.contains(str)){
                count++;
            }
        }
        return count;
    }
}
