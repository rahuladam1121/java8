package String;

public class CountingVowelsAndConstants {
    public static void main(String[] args) {

        String str = "motherfucker";

        char[] arr = str.toLowerCase().toCharArray();
        int vowelCount = 0;
        int consonantCount = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 'a' || arr[i] == 'e' || arr[i] == 'i' || arr[i] == 'o' || arr[i] == 'u') {
                vowelCount++;
            }else
                consonantCount++;
        }
        System.out.println("vowel count: " + vowelCount + " consonant: " + consonantCount);
    }
}
