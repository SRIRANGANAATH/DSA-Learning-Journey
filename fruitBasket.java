//leetcode 904 - FruitBasket solved optimally

import java.util.*;

class fruitBasket {
    public static void main(String[] args) {
        int[] basket = { 1, 2, 1, 2, 3 };
        int left = 0, right = 0, maxLen = 0;
        int len = basket.length;
        HashMap<Integer, Integer> mpp = new HashMap<>();
        for (right = 0; right < len; right++) {
            mpp.put(basket[right], mpp.getOrDefault(basket[right], 0) + 1);
            while (mpp.size() > 2) {
                mpp.put(basket[left], mpp.get(basket[left]) - 1);
                if (mpp.get(basket[left]) == 0) {
                    mpp.remove(basket[left]);
                }
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        System.out.println(maxLen);
    }
}