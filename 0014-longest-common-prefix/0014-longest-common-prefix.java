class Solution {

    class Node {
        Node[] children = new Node[26];
        boolean flag = false;
    }

    Node root = new Node();

    public void insert(String word) {

        Node node = root;

        for (int i = 0; i < word.length(); i++) {

            int index = word.charAt(i) - 'a';

            if (node.children[index] == null) {
                node.children[index] = new Node();
            }

            node = node.children[index];
        }

        node.flag = true;
    }

    public String longestCommonPrefix(String[] strs) {

        if (strs == null || strs.length == 0) {
            return "";
        }

        for (String s : strs) {
            insert(s);
        }

        StringBuilder sb = new StringBuilder();

        Node node = root;

        while (true) {

            int count = 0;
            int index = -1;

            for (int i = 0; i < 26; i++) {

                if (node.children[i] != null) {
                    count++;
                    index = i;
                }
            }

            if (count != 1 || node.flag) {
                break;
            }

            sb.append((char) ('a' + index));

            node = node.children[index];
        }

        return sb.toString();
    }
}