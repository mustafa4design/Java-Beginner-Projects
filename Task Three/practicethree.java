import java.util.Scanner;
public class practicethree {
    public static void main(String[]args){
        String reverse="";
    Scanner input = new Scanner(System.in);
    System.out.println("Enter a string:");
    String str = input.nextLine();

    for(int i=str.length()-1; i>=0; i--){
        reverse = reverse+str.charAt(i);
    }
    System.out.println("The reverse of the string is:"+reverse);
input.close();
    
    }
    
}
