/*
class Node {
    int data;
    Node left, right;
    Node(int val){
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    public ArrayList<Integer> postOrder(Node root) {
        // code here
        ArrayList<Integer> result = new ArrayList<>();
        postorderHelper(root, result);
        return result;
    }
    
    void postorderHelper(Node root, ArrayList<Integer> result) {
        if (root == null)
            return;
        postorderHelper(root.left, result);   
        postorderHelper(root.right, result);  
        result.add(root.data);                
    }
    }
