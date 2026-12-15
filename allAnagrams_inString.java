import java.util.ArrayList;

public class allAnagrams_inString {
    public static void main(String[] args) {
        String s = "cba", p = "ab";
        int n1 = s.length(), n2 = p.length();
        if(n2 > n1){
            return;
        }
        ArrayList<Integer> result = new ArrayList<>();
        int[] freq = new int[26];
        for(int i = 0; i < n2; i++){
            freq[p.charAt(i) - 'a']++;
            freq[s.charAt(i) - 'a']--;
        }
        boolean valid = true;
        for(int i = 0; i < 26; i++){
            if(freq[i] != 0){
                valid = false;
                break;
            }
        }
        if(valid){
            result.add(0);
        }
        int left = 0, right = n2;
        for(int i = n2; i < n1; i++){
            freq[s.charAt(left) - 'a']++;
            freq[s.charAt(right) - 'a']--;
            left++;
            right++;
            valid = true;
            for(int j = 0; j < 26; j++){
                if(freq[j] != 0){
                    valid = false;
                    break;
                }
            }
            if(valid){
                result.add(left);
            }
        }
        System.out.println(result);
    }
}