/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
            if(root==null) return null;
            Queue<Node> gg=new LinkedList<>();
            gg.offer(root);
            int count=1;
            while(!gg.isEmpty()){
                int size=gg.size();
                Node prev=null;

                for(int a=0;a<size;a++){
                    Node cur=gg.poll();

                    if(prev!=null){
                        prev.next=cur;
                    }
                    prev=cur;

                    if(prev.left!=null){
                        gg.offer(cur.left);
                    }if(prev.right!=null){
                        gg.offer(cur.right);
                    }
                }
                prev.next=null;
            }
            return root;
        
    }
}