package String;

public class StringReverseWithoutBuiltInMethod {

    public static void main(String[] args) {

        String str = "Rahul";

        System.out.println(reverseString(str));
    }

    public static String reverseString(String str){

        char[] charArray = str.toCharArray();

        StringBuilder temp = new StringBuilder();
        for(int i = charArray.length - 1; i >= 0; i--){
            temp.append(charArray[i]);
        }
        String result = String.valueOf(temp);
        return result;
    }
}
