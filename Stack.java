package mypackage;

public class Stack{

int [] stack=new int[5];
int top = -1;

public void push(int value){
 if(top==4)
  System.out.println("Stack is Overflow!");
 else
  stack[++top]=value;
}

public void pop(){
 if(top==-1)
  System.out.println("Stack is Underflow!");
 else
  System.out.println(stack[top--]+" " +"popped from stack");
}

public void display(){
if(top==-1)
  System.out.println("\nStack is Empty.");
else
  System.out.println("Stack Elements:");

  for(int i=top; i>=0; i--)
    System.out.println(stack[i]+" ");
   
 System.out.println();
}
}