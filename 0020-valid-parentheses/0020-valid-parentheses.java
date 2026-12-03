class Solution {
    public boolean isValid(String s) {
        StringBuilder st = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                st.append(c);
            } else {
                if (st.length() == 0) return false;

                char top = st.charAt(st.length() - 1);

                if ((c == ')' && top != '(') ||
                    (c == '}' && top != '{') ||
                    (c == ']' && top != '['))
                    return false;

                st.deleteCharAt(st.length() - 1);
            }
        }

        return st.length() == 0;
    }
}