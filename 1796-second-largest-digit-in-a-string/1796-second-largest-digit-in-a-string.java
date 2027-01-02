class Solution {
    public int secondHighest(String s) {
        HashMap<Integer,Integer> hm = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(Character.isDigit(ch)) {
                int num = ch - '0';
                hm.put(num, hm.getOrDefault(num, 0) + 1);
            }
        }

        int max = -1;
        int smax = -1;

        for(int num : hm.keySet()) {
            if(num > max) {
                smax = max;
                max = num;
            }
            else if(num > smax) {
                smax = num;
            }
        }

        return smax;
    }
}