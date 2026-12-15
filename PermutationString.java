// //>>>>>>>>>>>>>>>>>LeetCode 567<<<<<<<<<<<<<<<<<<<<<<

//--------------better--------------
// import java.util.*;

// public class PermutationString {
// public static void main(String[] args) {
// String s1 = "ab";
// String s2 = "eibaoaoo";
// HashMap<Character, Integer> mpp1 = new HashMap<>();
// HashMap<Character, Integer> mpp2 = new HashMap<>();
// int n1 = s1.length();
// int left = 0, right = n1 - 1;
// int n2 = s2.length();
// if (n1 > n2) {
// System.out.println("Invalid");
// return;
// }
// for (int i = 0; i < n1; i++) {
// mpp1.put(s1.charAt(i), mpp1.getOrDefault(s1.charAt(i), 0) + 1);
// }
// for (int i = 0; i < n1; i++) {
// mpp2.put(s2.charAt(i), mpp2.getOrDefault(s2.charAt(i), 0) + 1);
// }
// if (mpp1.equals(mpp2)) {
// System.out.println("Valid");
// return;
// }
// for (int i = n1; i < n2; i++) {
// char outgoing = s2.charAt(left);

// mpp2.put(outgoing, mpp2.get(outgoing) - 1);

// if (mpp2.get(outgoing) == 0) {
// mpp2.remove(outgoing);
// }
// char incoming = s2.charAt(right + 1);

// mpp2.put(incoming, mpp2.getOrDefault(incoming, 0) + 1);
// left++;
// right++;
// if (mpp1.equals(mpp2)) {
// System.out.println("Valid");
// return;
// }
// }
// System.out.println("Invalid");
// }
// }

// Practice
// import java.util.*;

// public class PermutationString {
// public static void main(String[] args) {
// String s1 = "ab";
// String s2 = "eidbaooo";
// int n1 = s1.length(), n2 = s2.length();
// if (n1 > n2) {
// System.out.println("Invalid");
// return;
// }
// int left = 0, right = n1;
// HashMap<Character, Integer> mpp1 = new HashMap<>();
// HashMap<Character, Integer> mpp2 = new HashMap<>();
// for (int i = 0; i < n1; i++) {
// mpp1.put(s1.charAt(i), mpp1.getOrDefault(s1.charAt(i), 0) + 1);
// }
// for (int i = 0; i < n1; i++) {
// mpp2.put(s2.charAt(i), mpp2.getOrDefault(s2.charAt(i), 0) + 1);
// }
// if (mpp1.equals(mpp2)) {
// System.out.println("Valid");
// return;
// }
// for (int i = n1; i < n2; i++) {
// mpp2.put(s2.charAt(left), mpp2.get(s2.charAt(left)) - 1);
// if (mpp2.get(s2.charAt(left)) == 0) {
// mpp2.remove(s2.charAt(left));
// }
// mpp2.put(s2.charAt(right), mpp2.getOrDefault(s2.charAt(right), 0) + 1);
// if (mpp1.equals(mpp2)) {
// System.out.println("Valid");
// return;
// }
// left++;
// right++;
// }
// System.out.println("Invalid");
// }
// }

//------------Optimized--------------

// class PermutationString {
//     public static void main(String[] args) {
//         String s1 = "ab";
//         String s2 = "eidbaooo";
//         int n1 = s1.length(), n2 = s2.length();
//         if(n1 > n2){
//             System.out.println("Invalid");
//             return;
//         }
//         int left = 0, right = n1;
//         int[] freq = new int[26];
//         for(int i = 0; i < n1; i++){
//             freq[s1.charAt(i) - 'a']++;
//         }
//         for(int i = 0; i < n1; i++){
//             freq[s2.charAt(i) - 'a']--;
//         }
//         boolean valid = true;
//         for(int j = 0; j < 26; j++){
//             if(freq[j] != 0){
//                 valid = false;
//                 break;
//             }
//         }
//         if(valid){
//             System.out.println("Valid");
//             return;
//         }
//         for(int i = n1; i < n2; i++){
//             freq[s2.charAt(left) - 'a']++;
//             freq[s2.charAt(right) - 'a']--;
//             left++;
//             right++;
//             valid = true;
//             for(int j = 0; j < 26; j++){
//                 if(freq[j] != 0){
//                     valid = false;
//                     break;
//                 }
//             }
//             if(valid){
//                 System.out.println("Valid");
//                 return;
//             }
//         }
//         System.out.println("Invalid");
//     }
// }

//Practice
public class PermutationString {
    public static void main(String[] args) {
        String s1 = "ab", s2 = "eidbaooo";
        int n1 = s1.length(), n2 = s2.length();
        if (n1 > n2) {
            System.out.println("Invalid");
            return;
        }
        int[] freq = new int[26];
        for (int i = 0; i < n1; i++) {
            freq[s1.charAt(i) - 'a']++;
        }
        for (int i = 0; i < n1; i++) {
            freq[s2.charAt(i) - 'a']--;
        }
        boolean valid = true;
        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                valid = false;
                break;    
            }
        }
        if(valid){
            System.out.println("valid");
            return;
        }
        int left = 0, right = n1;
        for (int i = n1; i < n2; i++) {
            freq[s2.charAt(left) - 'a']++;
            freq[s2.charAt(right) - 'a']--;
            left++;
            right++;
            valid = true;
            for (int j = 0; j < 26; j++) {
                if (freq[j] != 0) {
                    valid = false;
                    break;
                }
            }
            if(valid){
                System.out.println("Valid");
                return;
            }
        }
        System.out.println("Invalid");
    }
}