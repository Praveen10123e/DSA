/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    static List<Integer> preorder(TreeNode root,List<Integer> l){
        if(root == null){
            return l;
        }
        l.add(root.val);
        preorder(root.left,l);
        preorder(root.right,l);
        return l;

    }
    public List<Integer> preorderTraversal(TreeNode root) {
        // List<Integer> ans = new ArrayList<>();

        // if (root == null)
        //     return ans;

        // Stack<TreeNode> st = new Stack<>();
        // st.push(root);

        // while (true) {

        //     if (st.isEmpty())
        //         break;

        //     TreeNode curr = st.pop();

        //     ans.add(curr.val);

        //     if (curr.right != null)
        //         st.push(curr.right);

        //     if (curr.left != null)
        //         st.push(curr.left);
        List<Integer> l = new ArrayList<>();

        preorder(root,l);
        return l;
        
    }
}