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
public class DiameterOpt {
  static int diameter=0;
  static int height(Node root){
    if(root==null){
      return 0;
    }
    int leftheight=height(root.left);
    int rightheight=height(root.right);
    diameter=Math.max(diameter,leftheight+rightheight);
    return 1+Math.max(leftheight,rightheight);
  }
  // static int diameter(Node root){
  //   if(root==null){
  //     return 0;
  //   }
  //   int leftheight=height(root.left);
  //   int rightheight=height(root.right);
  //   int currdiameter=leftheight+rightheight;
  //   int leftdiameter=diameter(root.left);
  //   int rightdiameter=diameter(root.right);
  //   return Math.max(currdiameter,Math.max(leftdiameter,rightdiameter));
  // }
  static Node createTree(Scanner sc){
    System.out.println("Enter the value of node: ");
    int value=sc.nextInt();
    if(value==-1){
      return null;
    }
    Node root=new Node(value);
    Queue<Node> q=new LinkedList<>();
    q.offer(root);
    while(!q.isEmpty()){
      Node curr=q.poll();
      System.out.println("Enter the left child of "+curr.data);
      int left=sc.nextInt();
      if(left!=-1){
        curr.left=new Node(left);
        q.offer(curr.left);
      }
      System.out.println("Enter the right child of "+curr.data);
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
      diameter=0;
      System.out.println("Height of the tree: "+height(root));
      System.out.println("Diameter of the tree: "+diameter);
    }
}