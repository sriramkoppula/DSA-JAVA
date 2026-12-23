package BT;
import java.util.*;
class Node{
  int data;
  Node left;
  Node right;
  Node(int data){
    this.data=data;
    this.left=null;
    this.right=null;
  }
}
public class RootToLeaf {
  static void rootToLeaf(Node root, List<Integer> curr, List<List<Integer>> res) {
        if (root == null) {
            return;
        }
        curr.add(root.data);
        if (root.left == null && root.right == null) {
            res.add(new ArrayList<>(curr));
        } else {
            rootToLeaf(root.left, curr, res);
            rootToLeaf(root.right, curr, res);
        }
        curr.remove(curr.size() - 1);
    }
  static Node createTree(Scanner sc){
    System.out.println("Enter the root:");
    int value=sc.nextInt();
    if(value==-1){
      return null;
    }
    Node root=new Node(value);
    Queue<Node>q=new LinkedList<>();
    q.offer(root);
    while(!q.isEmpty()){
      Node curr=q.poll();
      System.out.println("Enter left child of "+curr.data);
      int left=sc.nextInt();
      if(left!=-1){
        curr.left=new Node(left);
        q.offer(curr.left);
      }
      System.out.println("Enter right child of "+curr.data);
      int right=sc.nextInt();
      if(right!=-1){
        curr.right=new Node(right);
        q.offer(curr.right);
      }
    }
    return root;
  }
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      Node root=createTree(sc);
      List<List<Integer>>res=new ArrayList<>();
      List<Integer>curr=new ArrayList<>();
      rootToLeaf(root,curr,res);
      System.out.println(res);
    }
}