import java.util.Scanner;

class TooLongAdditionException extends Exception{
}

class NegativeAnswerException extends Exception{
}

class TooLongMultipicationException extends Exception{
}

public class Java_Program1{
public static void main(String[]args){

int first,second,add,substract,multiply;
float divide;

Scanner sc=new Scanner(System.in);

System.out.println("Enter Two Numbers:");
first=sc.nextInt();
second=sc.nextInt();

try{
 add=first+second;

   if(add>1000)
      throw new TooLongAdditionException();
    System.out.println("Addition: "+add);
}
catch(TooLongAdditionException e){
 System.out.println("Exception: Addition Result is greater than 1000!");
}

try{
 substract=first-second;
 if(substract<0)
  throw new NegativeAnswerException();
 System.out.println("Substraction:"+substract);
}

catch(NegativeAnswerException e){
 System.out.println("Exception: Substraction Result is Negative!");
}

try{
 multiply=first*second;

if(multiply>5000)
  throw new TooLongMultiplicationException();
System.out.println("Multiplication:"+multiply);
}
catch(TooLongMultiplicationException e){
 System.out.println("Exception:Multiplication result is greater than 5000");
}

try{
divide=(float)first/second;
System.out.println("Division:"+divide);
}
catch(ArithmeticException e){
 System.out.println("Exception: Division by zero is not allowed!");
}
}
}