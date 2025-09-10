class greatestofnumbers
{
	public static void main(String args[])
	{
	 int n1=4,n2=9,n3=12;
	if(n1>n2)
	{
		if(n1>n3)
		{
			System.out.println("n1 is greater");
		}
		else{
			System.out.println("n3 is greater");
		}
	}else{
		if(n2>n3)
		{
			System.out.println("n2 is greater");
		}
		else{
			System.out.println("n3 is greater");
		}
	}
	}
}


//

class greatestofnumbers1
{
	public static void main(String args[])
	{
	int n1=4,n2=9,n3=1;
	if(n1>n2 && n1>n3)
	{
		System.out.println("n1 is greatest");
	}else{
		
		if(n2>n3)
		{
			System.out.println("n2 is greater");
		}
		else{
			System.out.println("n3 is greater");
		}
	}
	}
}


//


class greatestofnumbers2
{
	public static void main(String args[])
	{
	int n1=4,n2=9,n3=1;

	System.out.println(    (n1>n2 && n1>n3)   ?  (("n1 is greatest"))  :   ((n2>n3))  ?  ("n2 is greater"):("n3 is greater")                 );
	}
}

//

class print12
{
	public static void main(String args[])
	{
	int num= 16;
	double n1= Math.sqrt(num);
	int n2=(int)(n1);
		
	System.out.println( ((num>=10 && num<=99))?(num%2==0)?("it is a even 2 digit number"):("it is odd 2 digit number")) : ((n1==n2)) ? ("It is a perfect Square"): (" not a perfect square")) );
	}
}



