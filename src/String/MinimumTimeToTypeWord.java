package String;

public class MinimumTimeToTypeWord {

    public static void main(String[] args) {

        String s = "zjpc";
        System.out.println(countSeconds(s));
    }

    private static int countSeconds(String s) {

        int totalTime = 0;
        char prev = 'a';

        for(char curr: s.toCharArray()){
            int clockWise = Math.abs(curr - prev);
            int antiClockWise = 26 - clockWise;
            totalTime+= Math.min(clockWise, antiClockWise) +1;
            prev = curr;
        }
        return totalTime;
    }
}
