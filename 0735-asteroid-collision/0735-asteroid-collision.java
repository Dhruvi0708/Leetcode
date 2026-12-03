class Solution {

    public int[] asteroidCollision(int[] asteroids) {

        ArrayList<Integer> list = new ArrayList<>();

        for (int asteroid : asteroids) {

            list.add(asteroid);

            int i = list.size() - 1;

            while (i > 0 &&
                    list.get(i - 1) > 0 &&
                    list.get(i) < 0) {

                int left = list.get(i - 1);
                int right = list.get(i);

                if (Math.abs(left) > Math.abs(right)) {
                    list.remove(i);
                    break;
                } else if (Math.abs(left) < Math.abs(right)) {
                    list.remove(i - 1);
                    i--;
                } else {
                    list.remove(i);
                    list.remove(i - 1);
                    break;
                }
            }
        }

        int[] ans = new int[list.size()];

        for (int i = 0; i < list.size(); i++)
            ans[i] = list.get(i);

        return ans;
    }
}