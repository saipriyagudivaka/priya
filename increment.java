//uniary operator
class increment
{
	public static void main(String args[])
	{
		int x=44;
		int y=445;
	System.out.println(x);
	System.out.println(++x);
	System.out.println(y);
	System.out.println(y++);
	System.out.println(y);
	}
}
//
class increment1
{
	public static void main(String args[])
	{
		int x=44,y;
		y=x++ + ++x;
		System.out.println(x + " " +y);
	}
}
//
class increment2
{
	public static void main(String args[])
	{
		int x=45,y=55;
		System.out.println(--x + " " +y--);
		System.out.println(x + " " +y);
	}
}

//

class increment3
{
	public static void main(String args[])
	{
		int x=45,y=43,z=34;
		System.out.println(z= x++ - y-- + ++z - ++y + y++ - x++ + --y - z-- + x -(y/2));
		System.out.println(z + " ");
	}
}

//
class increment4
{
	public static void main(String args[])
	{
		int x=45;
		if(true && true && true && ++x==46)
		{
			//block of statements
		}

		System.out.println(x);
	}
}

//

class increment5
{
	public static void main(String args[])
	{
		int x=45;
		if(false  || ++x==49)
		{
			//block of statements
		}

		System.out.println(x);
	}
}


//

class increment6
{
	public static void main(String args[])
	{
		int x=45,y=0,z=67;


	System.out.println(y=x++ - --y + y++ - --x + z-- - ++z);
	System.out.println(y);
	
	}
}	

//

class increment7
{
	public static void main(String args[])
	{
		long number =3578945799l;
	System.out.println(number);
	
	}
}	

//

class increment8
{
	public static void main(String args[])
	{
		float number =35.8945799f;
	System.out.println(number);
	
	}
}	















