class Solution {
    class Node {
        Node[] children = new Node[26];
        List<String> suggestions = new ArrayList<>();
    }

    public List<List<String>> suggestedProducts(String[] products,
                                                String searchWord) {
        Arrays.sort(products);

        Node root = new Node();

        for (String product : products) {
            Node curr = root;

            for (char ch : product.toCharArray()) {
                int index = ch - 'a';

                if (curr.children[index] == null)
                    curr.children[index] = new Node();

                curr = curr.children[index];

                if (curr.suggestions.size() < 3)
                    curr.suggestions.add(product);
            }
        }

        List<List<String>> ans = new ArrayList<>();
        Node curr = root;

        for (char ch : searchWord.toCharArray()) {
            if (curr != null)
                curr = curr.children[ch - 'a'];

            if (curr == null)
                ans.add(new ArrayList<>());
            else
                ans.add(curr.suggestions);
        }

        return ans;
    }
}