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
public class BoundaryTraversal {
  static boolean isLeaf(Node root){
    return root.left==null && root.right==null;
  }
  static void addleftBoundary(Node root,List<Integer>res){
    Node curr=root.left;
    while(curr!=null){
      if(!isLeaf(curr)){
        res.add(curr.data);
      }
      if(curr.left!=null){
        curr=curr.left;
      }else{
        curr=curr.right;
      }
    }
  }
  static void addleaf(Node root,List<Integer>res){
    if(root==null){
      return ;
    }
    if(isLeaf(root)){
      res.add(root.data);
      return;
    }
    addleaf(root.left,res);
    addleaf(root.right,res);
  }
  static void addrightBoundary(Node root,List<Integer>res){
    Node curr=root.right;
    List<Integer>temp=new ArrayList<>();
    while(curr!=null){
      if(!isLeaf(curr)){
        temp.add(curr.data);
      }
      if(curr.right!=null){
        curr=curr.right;
      }else{
        curr=curr.left;
      }
    }
    Collections.reverse(temp);
    res.addAll(temp);
  }
  static List<Integer> boundaryTraversal(Node root){
    List<Integer>res=new ArrayList<>();
    if(root==null){
      return res;
    }
      if (!isLeaf(root)) {
        res.add(root.data);
      }
    addleftBoundary(root,res);
    addleaf(root,res);
    addrightBoundary(root,res);
    return res;
  }
  static Node createTree(Scanner sc){
    System.out.println("Enter Root value:");
    int value=sc.nextInt();
    if(value==-1){
      return null;
    }
    Queue<Node>q=new LinkedList<>();
    Node root=new Node(value);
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
      System.out.print("Boundary Traversal is: "+boundaryTraversal(root));
    }
}