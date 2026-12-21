
class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        return check(s1, s2, 0, 0, 0, new HashSet<>());
    }

    Set<String> visited = new HashSet<>();

    boolean check(String s1, String s2, int i, int j, int diff,
                  Set<String> visited) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) return false;
        visited.add(key);

        // Numbers in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            while (i < s1.length() && Character.isDigit(s1.charAt(i))) {
                num = num * 10 + s1.charAt(i) - '0';
                i++;

                if (check(s1, s2, i, j, diff + num, visited))
                    return true;
            }
            return false;
        }

        // Numbers in s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            while (j < s2.length() && Character.isDigit(s2.charAt(j))) {
                num = num * 10 + s2.charAt(j) - '0';
                j++;

                if (check(s1, s2, i, j, diff - num, visited))
                    return true;
            }
            return false;
        }

        // Match letters
        if (diff == 0 && i < s1.length() && j < s2.length()) {
            if (s1.charAt(i) == s2.charAt(j)) {
                return check(s1, s2, i + 1, j + 1, 0, visited);
            }
        }

        // Extra characters represented by s1
        if (diff > 0 && j < s2.length()) {
            return check(s1, s2, i, j + 1, diff - 1, visited);
        }

        // Extra characters represented by s2
        if (diff < 0 && i < s1.length()) {
            return check(s1, s2, i + 1, j, diff + 1, visited);
        }

        return false;
    }
}
