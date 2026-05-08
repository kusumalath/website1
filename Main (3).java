import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    System.out.println("enter first number");
	    int a = sc.nextInt();
	    System.out.println("enter second number");
	    int b = sc.nextInt();
	    System.out.println("enter third number");
	    int c = sc.nextInt();
	    System.out.println("enter the operation");
	    char op = sc.next().charAt(0);
	    
	    switch(op) {
	    case '+':
	        System.out.println("add");
	        break;
	   case '-':
	       System.out.println("sub");
	       break;
	   case '*':
	       System.out.println("mul");
	       break;
	   case '/':
	       System.out.println("div");
	       break;
	   default:
	   System.out.println("invalid operator");
	    }
	}
}