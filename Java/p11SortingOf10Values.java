import java.util.*;
class Sort
{
	public static void main(String args[])
	{
		Scanner in=new Scanner(System.in);
		int array[]=new int[10];
		System.out.println("enter "+array.length+" values");
		int count=1;
		for(int i=0;i<array.length;i++)
		{
			System.out.print("value "+(i+1)+" : ");
			array[i]=in.nextInt();
		}
		Arrays.sort(array);
		System.out.println("Sorted Array : ");
		for(int j=0;j<array.length;j++)
		{
			System.out.println(array[j]);
		}
	}
}