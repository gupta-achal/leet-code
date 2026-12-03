class Solution {
    public String tree2str(TreeNode root) {

        if (root == null) return "";

        Stack<TreeNode> st = new Stack<>();
        StringBuilder ans = new StringBuilder();

        st.push(root);

        while (!st.isEmpty()) {

            TreeNode node = st.pop();

            if (node == null) {
                ans.append(")");
                continue;
            }

            ans.append("(").append(node.val);

            // Closing marker for this node
            st.push(null);

            if (node.right != null) {
                st.push(node.right);
            }

            if (node.left != null) {
                st.push(node.left);
            } 
            else if (node.right != null) {
                ans.append("()");
            }
        }

        return ans.substring(1, ans.length() - 1);
    }
}