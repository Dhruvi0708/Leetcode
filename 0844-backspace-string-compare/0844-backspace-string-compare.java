class Solution {
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1, j = t.length() - 1;
        int a = 0, b = 0;

        while (i >= 0 || j >= 0) {

            while (i >= 0) {
                if (s.charAt(i) == '#') a++;
                else if (a > 0) a--;
                else break;
                i--;
            }

            while (j >= 0) {
                if (t.charAt(j) == '#') b++;
                else if (b > 0) b--;
                else break;
                j--;
            }

            if (i < 0 || j < 0)
                return i == j;

            if (s.charAt(i) != t.charAt(j))
                return false;

            i--;
            j--;
        }

        return true;
    }
}