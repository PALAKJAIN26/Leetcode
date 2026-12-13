import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        int cand1 = 0;
        int cand2 = 0;
        int count1 = 0;
        int count2 = 0;

        for (int i = 0; i < n; i++) {
            int val = nums[i];
            if (val == cand1) {
                count1++;
            } else if (val == cand2) {
                count2++;
            } else if (count1 == 0) {
                cand1 = val;
                count1 = 1;
            } else if (count2 == 0) {
                cand2 = val;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        int actual1 = 0;
        int actual2 = 0;
        for (int i = 0; i < n; i++) {
            int val = nums[i];
            if (val == cand1) {
                actual1++;
            } else if (val == cand2) {
                actual2++;
            }
        }

        List<Integer> result = new ArrayList<>();
        int threshold = n / 3;
        if (actual1 > threshold) {
            result.add(cand1);
        }
        if (actual2 > threshold) {
            result.add(cand2);
        }

        return result;
    }
}