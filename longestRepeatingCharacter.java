import java.util.*;

public class longestRepeatingCharacter {
    public static void main(String[] args) {
        String s = "AABABBA";
        int k = 1;
        int left = 0, maxFreq = 0, maxLen = 0;
        int len = s.length();
        int size = 0;
        int replacement = 0;
        HashMap<Character, Integer> mpp = new HashMap<>();
        for (int right = 0; right < len; right++) {
            mpp.put(s.charAt(right), mpp.getOrDefault(s.charAt(right), 0) + 1);
            maxFreq = Math.max(maxFreq, mpp.get(s.charAt(right)));
            size = right - left + 1;
            replacement = size - maxFreq;
            while(replacement > k){
                mpp.put(s.charAt(left), mpp.get(s.charAt(left)) - 1);
                if(mpp.get(s.charAt(left)) == 0){
                    mpp.remove(s.charAt(left));
                }
                left++;
                size = right - left + 1;
                replacement = size - maxFreq;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        System.out.println(maxLen);
    }
}
