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
public class countNodes {
    static Node createTree(Scanner sc) {
        System.out.println("Enter root value:");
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
    static int countnodes(Node root) {
        if (root == null) {
            return 0;
        }
        return 1 + countnodes(root.left)+ countnodes(root.right);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node root = createTree(sc);
        System.out.println("Total nodes: " + countnodes(root));
    }
}
