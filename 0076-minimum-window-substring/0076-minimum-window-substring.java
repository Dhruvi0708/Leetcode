class Solution {

    public String minWindow(String s, String t) {

        if (s.length() < t.length())
            return "";

        int[] freq = new int[128];

        for (char c : t.toCharArray())
            freq[c]++;

        int left = 0;
        int right = 0;
        int remaining = t.length();

        int minLen = Integer.MAX_VALUE;
        int start = 0;

        while (right < s.length()) {

            char ch = s.charAt(right);

            if (freq[ch] > 0)
                remaining--;

            freq[ch]--;

            right++;

            while (remaining == 0) {

                if (right - left < minLen) {
                    minLen = right - left;
                    start = left;
                }

                char leftChar = s.charAt(left);

                freq[leftChar]++;

                if (freq[leftChar] > 0)
                    remaining++;

                left++;
            }
        }

        return minLen == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLen);
    }
}
