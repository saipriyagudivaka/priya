class twodigit
{
	public static void main(String args[])
	{
	int num= 16;
	int n2=(int)(n1);

	if(num>=10 && num<=99)
	{
		if(num%2==0)
		{
			System.out.println("it is a even 2 digit number");
	
		}else{
			System.out.println("it is odd 2 digit number");
		}
	}
	else
	{
		double n1= Math.sqrt(num);
		if(n1==n2)
		{
			System.out.println("It is a perfect Square");
		}
		else{
			System.out.println(" not a perfect square");
		}
	}
	}
}


//

class twodigit1
{
	public static void main(String args[])
	{
	int num= 16;
	double n1= Math.sqrt(num);
	int n2=(int)(n1);
		
	System.out.println( ((num>=10 && num<=99))?(num%2==0)?("it is a even 2 digit number"):("it is odd 2 digit number")) : ((n1==n2)) ? ("It is a perfect Square"): (" not a perfect square")) );
	}
}