class Solution {
    static int max = 0;

    public boolean isBalanced(TreeNode root) {
        max = 0; // Reset for every test case

        if (root == null) {
            return true;
        }

        maxDiff(root);
        return max <= 1;
    }

    private static int maxDiff(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = maxDiff(root.left);
        int right = maxDiff(root.right);

        max = Math.max(max, Math.abs(right - left));

        return 1 + Math.max(left, right);
    }
}