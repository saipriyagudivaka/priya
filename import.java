//loops
class f12
{
	public static void main(String args[])
	{
	int x,count=0,number=1000;

	for( x=1;x<=number;x++)
	{
		if(number%x==0)
		{
			count++;
		}
	}
		if(count>=10)
		{
			System.out.println("it is a supernumber");
		}
		else{
			System.out.println("it is not a supernumber");
	}
}
//
class f13
{
	public static void main(String args[])
	{
	int x,count=0,number=17;

	for( x=1;x<=number;x++)
	{
		if(number%x==0)
		{
			count++;
		}
	}
		if(count>=10)
		{
			System.out.println("it is a supernumber");
		}
		else{
			System.out.println("it is not a supernumber");
		}
	}
}

//factorial of 5!
class f14
{
	public static void main(String args[])
	{
	int fact=1,x,sum=0;
	for(x=1;x<=1000;x++)
	{
		fact*=x;
		sum=sum+fact;
	}
		System.out.println("factorial of 1000 sum:"+sum);
	
	}
}





























