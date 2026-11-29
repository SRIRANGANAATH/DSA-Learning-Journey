// public class longest_1s {
//     public static void main(String[] args) {
//         int[] arr = { 1, 1, 0, 0, 1, 1, 1, 0 };
//         int k = 2;
//         int remainingK = k;

//         int left = 0, maxLen = 0;
//         int n = arr.length;

//         for (int right = 0; right < n; right++) {
//             if (arr[right] == 0) {
//                 remainingK--;
//             }

//             while (remainingK < 0) {
//                 if (arr[left] == 0) {
//                     remainingK++;
//                 }
//                 left++;
//             }

//             maxLen = Math.max(maxLen, right - left + 1);
//         }

//         System.out.println(maxLen);
//     }
// }


//Second Implementation
public class longest_1s {
    public static void main(String[] args) {
        int[] arr = { 1, 1, 0, 0, 1, 1, 1, 0 };
        int k = 2;
        int left = 0, maxLen = 0;
        int zeroCount = 0, n = arr.length;
        for (int right = 0; right < n; right++) {
            if (arr[right] == 0) {
                zeroCount++;
            }
            while (zeroCount > k) {
                if (arr[left] == 0) {
                    zeroCount--;
                }
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        System.out.println(maxLen);
    }
}

//All solved optimally