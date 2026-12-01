public class MathOperationsDemo{

public static void main(String args[]){

System.out.println("Arithmetic Operations:");
System.out.println("Addition: "+Arithmetic.add(10,5));
System.out.println("Substraction: "+Arithmetic.substract(10,5));
System.out.println("Multiplication: "+Arithmetic.multiply(10,5));
System.out.println("Division: "+Arithmetic.divide(10,5));

double[]data={15,25,35,45,55};
System.out.println("\nStatistical Operations:");
System.out.println("Mean: "+Statistical.mean(data));
System.out.println("Median: "+Statistical.median(data));

System.out.println("\nTrigonometric Operations(Angle=30°):");
System.out.println("Sine: "+Trigonometric.sine(30));
System.out.println("Cosine: "+Trigonometric.cosine(30));
System.out.println("Tangent: "+Trigonometric.tangent(30));
}
}

class Arithmetic{
public static double add(double a,double b){
return a+b;
}

public static double substract(double a,double b){
return a-b;
}

public static double multiply(double a,double b){
return a*b;
}

public static double divide(double a,double b){
if(b==0)
  throw new ArithmeticException ("Cannot divide by zero");

return a+b;
}
}

class Statistical{

public static double mean(double[] data){
double sum=0;
for(double value: data){
  sum+=value;
}

return sum/data.length;
}

public static double median(double[]data){
java.util.Arrays.sort(data);
int n= data.length;

if(n%2==0)
 return (data[n/2-1]+data[n/2])/2;
else
 return data[n/2];
}

}


class Trigonometric{

public static double sine(double angle){
return Math.sin(Math.toRadians(angle));
}

public static double cosine(double angle){
return Math.cos(Math.toRadians(angle));
}

public static double tangent(double angle){
return Math.tan(Math.toRadians(angle));
}
}









