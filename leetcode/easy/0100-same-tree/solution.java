class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {

        // Both trees are empty
        if (p == null && q == null)
            return true;

        // One tree is empty
        if (p == null || q == null)
            return false;

        // Check node values
        if (p.val != q.val)
            return false;

        // Check left and right subtrees
        return isSameTree(p.left, q.left) &&
               isSameTree(p.right, q.right);
    }
}