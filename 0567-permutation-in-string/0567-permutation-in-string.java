class Solution {

    public boolean checkInclusion(String s1, String s2) {

        int m = s1.length();
        int n = s2.length();

        if (m > n)
            return false;

        int[] s1Count = new int[26];
        int[] window = new int[26];

        for (int i = 0; i < m; i++) {
            s1Count[s1.charAt(i) - 'a']++;
            window[s2.charAt(i) - 'a']++;
        }

        if (matches(s1Count, window))
            return true;

        for (int i = m; i < n; i++) {

            window[s2.charAt(i) - 'a']++;

            window[s2.charAt(i - m) - 'a']--;

            if (matches(s1Count, window))
                return true;
        }

        return false;
    }

    private boolean matches(int[] a, int[] b) {

        for (int i = 0; i < 26; i++) {

            if (a[i] != b[i])
                return false;
        }

        return true;
    }
}