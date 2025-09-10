//forloop 5!/3!(5!3!) ncr model

class f1
{
	public static void main(String args[])
	{
	int n=5,r=3,mul=1,mul1=1,mul2=1;
	for(int num=1;num<=n;num++)
	{
	mul=mul*num;
	}
	System.out.println(mul);
	for(int num1=1;num1<=r;num1++)
	{
	mul1=mul1*num1;
	}
	System.out.println(mul1);
	for(int num=1;num<=n-r;num++)
	{
	mul2=mul2*num;
	}
	System.out.println(mul2);
	int factor=mul/(mul1*mul2);
	System.out.println("n c r is :" + factor);
	}
}
// no of evens what are the even numbers
class f2
{
	public static void main(String args[])
	{
	int x,count=0;
	for(x=4438;x<903499;x+=2)
	{
	System.out.println(x);
	count++;
	}	
	System.out.println("count :"+count);
	}
}


// how many odd  numbers in the range of 99 to 4

class f3
{
	public static void main(String args[])
	{
	int count=0;

	for(int x=99;x>4;x--)
	{
		if(x%2!=0)
		{
			count++;
		}
	}

	System.out.println(count);

	}	
}
// print 99 to 4 numbers

class f4
{
	public static void main(String args[])
	{
	for(int x=99;x>4;x--)
	{
		System.out.println(x);
	}
	}
}

//print even numbers from 1 to 10

class f5
{
	public static void main(String args[])
	{
	int count=0;

	for(int x=1;x<=10;x++)
	{
		if(x%2==0)
		{
		System.out.println(x);
		}
	}
	}
}
// print odd numbers from 1 to 20

class f6
{
	public static void main(String args[])
	{
	int count=0;

	for(int x=1;x<=20;x++)
	{
		if(x%2!=0)
		{
		System.out.println(x);
		}
	}
	}
}

// print square of n natural numbers 1 to 20
class f7
{
	public static void main(String args[])
	{

	for(int x=1;x<=20;x++)
	{
		int square =x*x;
		System.out.println("Square of n natural numbers:"+square);
	}
	}
}

//sum of  1 to 5 natural numbers

class f8
{
	public static void main(String args[])
	{
	int sum=0;
	for(int x=1;x<=5;x++)
	{
		sum+=x;
	}
		System.out.println("Sum of 1 to 5 natural numbers:"+sum);
	
	}
}
//factorial of 5!
class f9
{
	public static void main(String args[])
	{
	int fact=1;
	for(int x=5;x>=1;x--)
	{
		fact*=x;
	}
		System.out.println("factorial of 5!:"+fact);
	
	}
}
//multiplication table 8
class f10
{
	public static void main(String args[])
	{
	int fact=1,table=8;
	for(int x=1;x<=10;x++)
	{
		 fact=table*x;
		System.out.println(table +"X"+ x + "=" + fact);
	}
	
	}
}
//table 7 and result is divisible by 3

class f11
{
	public static void main(String args[])
	{
	int fact=1,table=7,factor=0;
	for(int x=1;x<=10;x++)
	{
		fact=table*x;
		factor=fact%3;
		System.out.println(table +"X"+ x + "=" + factor);
	}
	
	}
}

















































