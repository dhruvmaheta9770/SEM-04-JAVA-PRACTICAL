class OddNum
{
	public static void main(String args[])
	{
	   int count=0;
	   for(int i=1;i<=200;i+=2)
	   {
		  System.out.print("  "+i);
		  count++;
	   }
	   System.out.println();
	   System.out.println("there are number of odd in 1 to 100 : "+count);
	}
}