import java.util.*;
class Palindrome
{
	public static void main(String args[])
	{
		Scanner in = new Scanner(System.in);
		System.out.print("Enter a String : ");
		String Original = in.nextLine();
		
		String Reversed = new StringBuilder(Original).reverse().toString();
		System.out.println(Reversed);
		if(Original.equals(Reversed))
		{
			System.out.println("A Palindrome String");
		}
		else
		{
			System.out.println("A Non-Palindrome String");
		}
	}
}