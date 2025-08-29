public class b_level_order_traversal {
  public List<List<Integer>> levelOrder(TreeNode root){
    Queue<TreeNode> queue = new LinkedList<TreeNode>();
    List<List<Integer>> ans = new LinkedList<List<Integer>>();
    if(root == null) 
    return ans;

    queue.offer(root);
    while(!queue.isEmpty()){
      int levelNum = queue.size();
      
    }
  }
}
