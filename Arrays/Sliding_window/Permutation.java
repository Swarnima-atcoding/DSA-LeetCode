package Arrays.Sliding_window;

import java.util.Arrays;

public class Permutation {
    
class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if (n > m) {
            return false;
        }

        int[] count1 = new int[26];
        int[] count2 = new int[26];

        for (int i = 0; i < n; i++) {
            count1[s1.charAt(i) - 'a']++;
            count2[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(count1, count2)) {
            return true;
        }

        for (int right = n; right < m; right++) {

            char incoming = s2.charAt(right);
            char outgoing = s2.charAt(right - n);

            count2[incoming - 'a']++;
            count2[outgoing - 'a']--;

            if (Arrays.equals(count1, count2)) {
                return true;
            }
        }

        return false;
    }
}

}
