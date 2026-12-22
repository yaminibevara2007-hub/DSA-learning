
class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count character frequencies
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Count distinct characters
        int distinct = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        // Number of characters to remove
        int remove = distinct - k;

        if (remove <= 0) {
            return 0;
        }

        // Sort frequencies
        java.util.Arrays.sort(freq);

        int deletions = 0;

        // Remove characters with smallest frequencies
        for (int f : freq) {
            if (f > 0 && remove > 0) {
                deletions += f;
                remove--;
            }
        }

        return deletions;
    }
}
