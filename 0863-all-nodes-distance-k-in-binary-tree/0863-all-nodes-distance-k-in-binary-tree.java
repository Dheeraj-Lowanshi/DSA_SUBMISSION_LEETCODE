/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public void markParent(TreeNode root, Map<TreeNode, TreeNode> parent){
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode curr = q.poll();

            if(curr.left != null ){
                parent.put(curr.left, curr);
                q.offer(curr.left);
            }

            if(curr.right != null ){
                parent.put(curr.right, curr);
                q.offer(curr.right);
            }
        }
    }

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> ans = new ArrayList<>();
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        markParent(root, parent);

        Set<TreeNode> visited = new HashSet<>();

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(target);
        visited.add(target);

        int distance = 0;

        while(!q.isEmpty()){
            if(distance == k)
                break;

            int size=q.size();

            for(int i=0; i<size; i++){
                TreeNode curr = q.poll();

                if(curr.left != null && !visited.contains(curr.left)){
                    q.offer(curr.left);
                    visited.add(curr.left);
                }

                if(curr.right != null && !visited.contains(curr.right)){
                    q.offer(curr.right);
                    visited.add(curr.right);
                }

                TreeNode par=parent.get(curr);
                if(par != null && !visited.contains(par)){
                    q.offer(par);
                    visited.add(par);
                }
            }
            distance++;
        }
        while(!q.isEmpty()){
            ans.add(q.poll().val);
        }
        return ans;
    }
}