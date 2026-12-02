class Solution {
    public char repeatedCharacter(String s) {
        boolean[] seen = new boolean[26];
        int n = s.length();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            int idx = ch - 'a';

            if (seen[idx]) {
                return ch;
            }

            seen[idx] = true;
        }

        return ' ';
    }
}