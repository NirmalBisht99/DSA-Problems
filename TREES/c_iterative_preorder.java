import java.util.*;

public class c_iterative_preorder {
  public ArrayList<Integer> preorderTraversal(TreeNode root){
  ArrayList<Integer> preorder = new ArrayList<>();
  if(root == null) return preorder;
  Stack<TreeNode> st = new Stack<TreeNode>();
  st.push(root);
  while(!st.isEmpty()){
    root= st.pop();
    preorder.add(root.val);
    if(root.right != null){
      st.push(root.right);
    }
    if(root.left != null){
      st.push(root.left);
    }
  }
  return preorder;
  }

}
