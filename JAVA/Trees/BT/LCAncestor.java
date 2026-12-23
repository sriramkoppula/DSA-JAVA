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
public class LCAncestor {
  static Node LCA(Node root,int p,int q){
    if(root==null){
      return null;
    }
    if(root.data==p || root.data==q){
      return root;
    }
    Node left=LCA(root.left,p,q);
    Node right=LCA(root.right,p,q);
    if(left!=null && right!=null){
      return root;
    }
    if(left!=null){
      return left;
    }
    return right;
  }
  static Node createTree(Scanner sc){
    System.out.println("Enter root value: ");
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
      System.out.println("Value of P:");
      int p=sc.nextInt();
      System.out.println("Value of Q:");
      int q=sc.nextInt();
      System.out.println("LCA is: "+LCA(root,p,q).data);
    }
}