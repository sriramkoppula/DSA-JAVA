package BT;
import java.util.*;
class Node {
    int data;
    Node left, right;
    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
public class BalancedTreeOpt {
    static int checkBalance(Node root) {
        if (root == null) {
            return 0;
        }
        int leftHeight = checkBalance(root.left);
        if (leftHeight == -1) {
            return -1;
        }
        int rightHeight = checkBalance(root.right);
        if (rightHeight == -1) {
            return -1;
        }
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }
        return 1 + Math.max(leftHeight, rightHeight);
    }
    static Node createTree(Scanner sc) {
        System.out.println("Enter the root value:");
        int value = sc.nextInt();
        if (value == -1) {
            return null;
        }
        Node root = new Node(value);
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            Node curr = q.poll();
            System.out.println("Enter left child of " + curr.data);
            int left = sc.nextInt();
            if (left != -1) {
                curr.left = new Node(left);
                q.offer(curr.left);
            }
            System.out.println("Enter right child of " + curr.data);
            int right = sc.nextInt();
            if (right != -1) {
                curr.right = new Node(right);
                q.offer(curr.right);
            }
        }
        return root;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node root = createTree(sc);
        int result = checkBalance(root);
        if (result == -1) {
            System.out.println("Is Tree Balanced: false");
        } else {
            System.out.println("Is Tree Balanced: true");
        }
    }
}
