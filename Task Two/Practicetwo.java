import java.util.Scanner;
public class Practicetwo {
    public static void main(String[]args){
        String reverse="";
Scanner input = new Scanner(System.in);
System.out.println("Enter a string:");
String str = input.nextLine();

for(int i= str.length()-1; i>=0; i--){
    reverse = reverse+str.charAt(i);
}

if(str.equals(reverse)){
    System.out.println("The String is Palindrome");
}
else {
    System.out.println("The String is not Palindrome");
}

System.out.println("Trying Functions:");

System.out.println(str.toUpperCase());
System.out.println(str.length());
System.out.println(str.charAt(4));
System.out.println(str.startsWith("ra"));
input.close();
    }
}
