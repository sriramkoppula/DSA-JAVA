
class Node {
    int data;
    Node left, right;
    Node(int data) {
        this.data = data;
    }
}
public class LCA {
    static Node lowestCommonAncestor(Node root, int p, int q) {
        if(root == null) {
            return null;
        }
        if(p < root.data && q < root.data) {
            return lowestCommonAncestor(root.left, p, q);
        }
        if(p > root.data && q > root.data) {
            return lowestCommonAncestor(root.right, p, q);
        }
        return root;
    }
    public static void main(String[] args) {
        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);
        root.left.left = new Node(20);
        root.left.right = new Node(40);
        root.right.left = new Node(60);
        root.right.right = new Node(80);
        Node result = lowestCommonAncestor(root, 20, 40);
        System.out.println("LCA: " + result.data);
    }
}