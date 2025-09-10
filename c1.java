class c1
{
	public static void main(String args[])
 	{
	int n=12,m=34,sum;
	 sum=n+m;
	System.out.println("Sum:" + sum);
	}
}
//
class c2
{
	public static void main(String args[])
 	{
	int n=123456,count=0;
	while(n!=0)
	{
	n=n/10;
	count++;
	}
	System.out.println("Count :" + count);
	}
}

// java program to print the square of numbers

class c3
{
	public static void main(String args[])
	{
	int n =234,count=0;
	while(n!=0)
	{
	 int digit=n%10;
	
	 int square =digit*digit;

	 System.out.println("Square of " + digit + " = " + square);

	 count++;
	
	 n=n/10; 
	
	 }
	  System.out.println("Total digits :" + count);
	}
}

// reverse of a number 

class c4
{
	public static void main(String args[])
	{
	  int n=54657,rev,count;

	  while(n!=0)
	  {
	    int digit =n%10;
		rev=rev*10+digit;
	    
	    System.out.println("Reverse number:"+ rev);

	 	count++;

		n=n/10;
	  }

	}
}
             
	    
	    









































