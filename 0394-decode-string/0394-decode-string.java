class Solution {

    int index = 0;

    public String decodeString(String s) {
        return helper(s);
    }

    private String helper(String s) {

        StringBuilder ans = new StringBuilder();
        int num = 0;

        while (index < s.length()) {

            char ch = s.charAt(index);

            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }

            else if (ch == '[') {

                index++;

                String temp = helper(s);

                for (int i = 0; i < num; i++)
                    ans.append(temp);

                num = 0;
            }

            else if (ch == ']') {
                return ans.toString();
            }

            else {
                ans.append(ch);
            }

            index++;
        }

        return ans.toString();
    }
}