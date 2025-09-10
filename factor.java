// squares and cubes of a numbers from  1 to 15
class factor
{
	public static void main(String args[])	
	{
	int number=15,x;
	double square=0,cube=0;
	for(x=1;x<=number;x++)
	{
		square=Math.pow(x,2);
		cube=Math.pow(x,3);

	System.out.println(x + " "+ square + " " + cube);
	}
	}
}
// print the asci value from 0 to 127
class value
{
	public static void main(String args[])	
	{
	int number=127,x;
	for(x=0;x<=number;x++)
	{
		if(x>=65 && x<=90)
		{
		System.out.println(x+ "---->"+(char)(x+32));
		}
	}

	}
}