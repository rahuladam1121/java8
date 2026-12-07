package String;

public class LongestSubStringWithoutRepeatingChar {

    public static void main(String[] args) {

        String str = "aabdcf";

        int maxLength = 0;
        int left, right;

        for(left = 0, right = 0; right < str.length(); right++){

            int indexOfFirstAppearedChar = str.indexOf(str.charAt(right), left);

            if(indexOfFirstAppearedChar != right){
                left = indexOfFirstAppearedChar + 1;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }
        System.out.println(maxLength);

    }
}
