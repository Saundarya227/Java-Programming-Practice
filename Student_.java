import java.util.Scanner;

interface Sport{
int sportwt=10;

 void putwt();
}

class Student1{
int rn;

void getno(int n){
rn=n;
}
void putno(){
System.out.println("Roll No:"+rn);
}
}

class Test extends Student1{
int part1;
int part2;

void getmarks(int m1,int m2){
part1=m1;
part2=m2;
}
void putmarks(){
System.out.println("Marks in Part 1:"+part1);
System.out.println("Marks in  Part2:"+part2);
}
}

class Result extends Test implements Sport{
int total;

public void putwt(){
System.out.println("Sport Weightage:"+sportwt);
}

void display(){
  total=part1+part2+sportwt;
 putno();
 putmarks();
 putwt();
 System.out.println("Total Score:"+total);
}
}

public class Student_{
public static void main(String [] args){

Scanner sc=new Scanner(System.in);

Result r=new Result();

System.out.println("Enter Roll No:");
int rn=sc.nextInt();
r.getno(rn);

System.out.println("Enter marks for part1:");
int p1=sc.nextInt();

System.out.println("Enter marks for part2:");
int p2=sc.nextInt();

r.getmarks(p1,p2);

System.out.println("\n===Displaying Result===");
r.display();
sc.close();
}
}