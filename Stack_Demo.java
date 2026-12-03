import mypackage.Stack;

public class Stack_Demo{
public static void main(String[] args){

Stack s = new Stack();

System.out.println("\n---Displaying Stack Operations---");

s.push(20);
s.push(78);
s.push(16);
s.display();
s.pop();
s.display();
}
}
