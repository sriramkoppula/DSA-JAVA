package JAVA.STACK;
import java.util.*;
public class StackusingArray {
    static int arr[]=new int[5];
    static int top=-1;
    static void push(int data){
        if(top==arr.length-1){
            System.out.println("Stack overflow");
            return;
        }
        arr[++top]=data;
    }
    static void pop(){
        if(top==-1){
            System.out.println("Stack underflow");
            return;
        }
        System.out.println("Popped:-"+arr[top--]);
    }
    static void display(){
        if(top==-1){
            System.out.println("Stack is Empty");
            return;
        }
        for(int i=top;i>=0;i--){
            System.out.println(arr[i]+" ");
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        push(10);
        push(20);
        push(30);
        display();
        pop();
        display();
    }
}
