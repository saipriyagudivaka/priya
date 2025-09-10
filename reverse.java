//number =134000, reverse it 431 ,and i want print 134000
class reverse
{
	public static void main(String args[])
	{
	int num=134000,count1=0,count2=0,rem=0,rem1=0,rev=0,rev1=0;

	while(num!=0)
	{
	rem=num%10;
	rev=(rev*10)+rem;
	num/=10;
	count1++;
	}
	System.out.println(rev);

	while(rev!=0)
	{
	rem1=rev%10;
	rev1=(rev1*10)+rem1;
	rev/=10;
	count2++;
	}
	//System.out.println(rev1 + " " +count2);

	 int diff= count1-count2;
	// System.out.println(diff);
	 int number=(int)(rev1*Math.pow(10,diff));
	 System.out.println("orginal number:" + number);

	}
}
// powers of numbers
class powers
{
	public static void main(String args[])
	{
	int num=8940523,rem=0,pow=0,power=0,r=0,num1=num,count=0,count1=0;
	while(num!=0)
	{
	num/=10;
	count++;
	}
	while(num1!=0)
	{
	count1++;
	rem=num1%10;//3//5
	num1/=10;//894052//8940
		if(count1<=count-1)
		{
		pow=num1%10;//2//0
		System.out.println((int)Math.pow(rem,pow));//(3,2)
		}
		else
		System.out.println((int)Math.pow(rem,rem));
	}
	}
}




























