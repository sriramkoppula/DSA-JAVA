class Node {
    int data;
    Node left;
    Node right;
    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}
public class ValidateBST {
    static boolean isValidBST(Node root) {
        return check(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    static boolean check(Node root, long min, long max) {
        if(root == null) {
            return true;
        }
        if(root.data <= min || root.data >= max) {
            return false;
        }
        return check(root.left, min, root.data) &&
               check(root.right, root.data, max);
    }
    public static void main(String[] args) {
        Node root = new Node(40);
        root.left = new Node(20);
        root.right = new Node(60);
        root.left.left = new Node(10);
        root.left.right = new Node(50);
        boolean result = isValidBST(root);
        if(result) {
            System.out.println("Valid BST");
        } else {
            System.out.println("Invalid BST");
        }
    }
}