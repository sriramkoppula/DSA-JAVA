package BT;

import java.util.*;
class Node {
    int data;
    Node left, right;
    Node(int data) {
        this.data = data;
    }
}
class Pair {
    Node node;
    long index;
    Pair(Node node, long index) {
        this.node = node;
        this.index = index;
    }
}
public class width {
    static Node createTree(Scanner sc) {
        System.out.print("Enter root value: ");
        int val = sc.nextInt();
        if (val == -1) return null;
        Node root = new Node(val);
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            Node curr = q.poll();
            System.out.print("Enter left child of " + curr.data + ": ");
            int left = sc.nextInt();
            if (left != -1) {
                curr.left = new Node(left);
                q.offer(curr.left);
            }
            System.out.print("Enter right child of " + curr.data + ": ");
            int right = sc.nextInt();
            if (right != -1) {
                curr.right = new Node(right);
                q.offer(curr.right);
            }
        }
        return root;
    }
    static int widthOfBinaryTree(Node root) {
        if (root == null) return 0;
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));
        long maxWidth = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            long minIndex = q.peek().index;
            long first = 0;
            long last = 0;
            for (int i = 0; i < size; i++) {
                Pair p = q.poll();
                Node curr = p.node;
                long idx = p.index - minIndex;
                if (i == 0) first = idx;
                if (i == size - 1) last = idx;
                if (curr.left != null) {
                    q.offer(new Pair(curr.left, 2 * idx + 1));
                }
                if (curr.right != null) {
                    q.offer(new Pair(curr.right, 2 * idx + 2));
                }
            }
            long width = last - first + 1;
            maxWidth = Math.max(maxWidth, width);
        }
        return (int) maxWidth;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node root = createTree(sc);
        System.out.println("Maximum Width: " + widthOfBinaryTree(root));
    }
}
