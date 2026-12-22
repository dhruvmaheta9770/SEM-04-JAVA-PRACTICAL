
import java.util.*;

class SumRecursion
{
    static int index = 0, sum = 0;
    static int array[] = new int[5];

    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter "+array.length+" values :");

        for(int i = 0; i < array.length; i++)
        {
            array[i] = in.nextInt();
        }

        Recursive();

        System.out.println("Sum Of All Array Elements = " + sum);
    }

    static void Recursive()
    {
        if(index == array.length)
        {
            return;
        }

        sum += array[index];
        index++;

        Recursive();
    }
}
