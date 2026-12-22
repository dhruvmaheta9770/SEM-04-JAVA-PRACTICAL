import java.util.*;
class Check
{
	public static void main(String args[])
	{
		Scanner in = new Scanner(System.in);
		System.out.print("Enter A Value : ");
		int val = in.nextInt();
		if(val == 0 )
		{
			System.out.println("Entered Number Is Zero");
		}
		else if(val < 0)
		{
			System.out.println("Entered Number Is A Negative Value");	
		}
		else
		{
			System.out.println("Entered Number Is A Positive Value");
		}
	}
}