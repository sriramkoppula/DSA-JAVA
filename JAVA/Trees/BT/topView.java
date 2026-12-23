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
class topView{
  static class Pair{
    Node node;
    int hd;
    Pair(Node node,int hd){
      this.node=node;
      this.hd=hd;
    }
  }
  static Node createTree(Scanner sc){
    System.out.println("Enter Root Value: ");
    int value=sc.nextInt();
    if(value==-1){
      return null;
    }
    Node root =new Node(value);
    Queue<Node> q=new LinkedList<>();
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
  static void topview(Node root){
    if(root==null){
      return;
    }
    Queue<Pair> q1=new LinkedList<>();
    Map<Integer,Integer> map=new TreeMap<>();
    q1.offer(new Pair(root,0));
    while(!q1.isEmpty()){
      Pair p=q1.poll();
      Node curr=p.node;
      int hd=p.hd;
      if(!map.containsKey(hd)){
        map.put(hd,curr.data);
      }
      if(curr.left!=null){
        q1.add(new Pair(curr.left,hd-1));
      }
      if(curr.right!=null){
        q1.add(new Pair(curr.right,hd+1));
      }
    }
    for(int value:map.values()){
      System.out.print(value+" ");
    }
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    Node root=createTree(sc);
    topview(root);
  }
}