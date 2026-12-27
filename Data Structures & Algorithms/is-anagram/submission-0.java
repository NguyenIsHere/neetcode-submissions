class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        int n = s.length();
        int[] sArr = new int[26];
        int[] tArr = new int[26];

        for (int i = 0; i < n; i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            sArr[c1 - 'a']++;
            tArr[c2 - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (sArr[i] != tArr[i])
                return false;
        }

        return true;
    }
}
