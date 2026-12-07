package String;

import java.util.stream.Collectors;

public class SumOfDigitAfterStringConvert {

    public static void main(String[] args) {

        String s = "iiii";
        int k = 1;
        System.out.println(getLucky(s,k));
    }

    private static int getLucky(String s, int k) {

        String str = s.chars()
                .mapToObj(ch -> String.valueOf(ch - 'a' +1))
                .collect(Collectors.joining());
//        System.out.println(str);

        int sum = str.chars().map(ch -> ch - '0').sum();
        for(int i = 1; i < k; i++){
            sum = getDigitSum(sum);
        }
        return sum;
    }

    private static int getDigitSum(int num) {

        int sum = 0;
        while(num>0){
            sum += num%10;
            num /= 10;
        }
        return sum;
    }
}
