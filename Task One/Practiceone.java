import java.util.Scanner;
public class Practiceone{ //class
     public static void main(String[]args){  //main method
String name;
char section;

Scanner input = new Scanner(System.in);
System.out.println("Enter your name:");
name = input.nextLine();

Scanner input1 = new Scanner(System.in);
System.out.println("Enter the section:");
section = input.nextLine().charAt(0);

System.out.println("STUDENT INFORMATION:");
System.out.println(""+name);
System.out.println(""+section);
input.close();
     }
}