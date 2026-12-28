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
class BinaryTreeInOrderTraversalSolution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> dataList = new ArrayList<>();

        recInorderTraverse(dataList, root);

        return dataList;
    }

    // Recursive function to traverse the Tree starting from the root node. 
    private void recInorderTraverse(List<Integer> list, TreeNode root){
        
        // If the root is null, nothing to do, return 
        if (root == null){
            return;
        }

        // InOrder Traversal means "Left, Root, Right"
        
        // Traverse the left node first if not null
        if(root.left != null){
            recInorderTraverse(list, root.left);
        }

        // Add the value from the root
        list.add(root.val);


        // Traverse the right node if it is not null
        if(root.right != null){
            recInorderTraverse(list, root.right);
        }

    }
}
