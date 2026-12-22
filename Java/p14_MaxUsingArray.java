import java.util.*;
class MaxRecursion
{
	static int a=0;
	public static void main(String args[])
	{
		Recursive();
	}
	static void Recursive()
	{
		
		if(a <= 5)
		{
			Recursive();
		}
	}
}