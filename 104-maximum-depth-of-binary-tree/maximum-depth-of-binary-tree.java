// /**
//  * Definition for a binary tree node.
//  * public class TreeNode {
//  *     int val;
//  *     TreeNode left;
//  *     TreeNode right;
//  *     TreeNode() {}
//  *     TreeNode(int val) { this.val = val; }
//  *     TreeNode(int val, TreeNode left, TreeNode right) {
//  *         this.val = val;
//  *         this.left = left;
//  *         this.right = right;
//  *     }
//  * }
//  */
// class Solution {
//     public int maxDepth(TreeNode root) {
//         int depth =0 ;
//         if(root == null){
//             return depth;
//         }
//         Queue<TreeNode> q = new LinkedList<>();
//         q.add(root);

//         while(!q.isEmpty()){
//             int size = q.size();
//             for(int i=0;i<size;i++){

//                 TreeNode current = q.remove();
//                 if(current.left!=null){
//                     q.add(current.left);
//                 }
//                 if(current.right!=null){
//                     q.add(current.right);
//                 }
//             }
//             depth++;
//         }
//         return depth;
//     }
// }

class Solution {
    public int maxDepth(TreeNode root) {
        if(root == null){
            return 0;
        }
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        return 1+Math.max(left,right);

    }
}