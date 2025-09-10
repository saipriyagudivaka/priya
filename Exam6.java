class Exam6 {
    public static void main(String args[]) {
        String designation = "Manager", location = "local";
        int experience = 8, final_salary, salary = 0, bonus = 10000, city_allowance = 5000,pf=0,rating=5;
	double tax=0;
       

        if (designation.equals("Manager"))
            salary = 70000;
        else if (designation.equals("Developer"))
            salary = 50000;
        else if (designation.equals("Tester"))
            salary = 40000;
        else
            salary = 30000;

        System.out.println("Basic Salary = " + salary);   

        final_salary = salary;

        if (experience > 5) {
            final_salary += bonus;
        }
        System.out.println("Salary After Bonus = " + final_salary);



        if (location.equals("Metro")) {
            final_salary += city_allowance;
        }
	
	 System.out.println(" Salary After cityallowance  = " + final_salary);


	if(rating==5)	
	
	pf=15000;

	else if(rating ==4)

	pf=10000;

	else if(rating ==3)

	pf=5000;

	else
	
	System.out.println("No tax");

	final_salary+=pf;

	System.out.println("Salary after PerfomanceBonus :" + final_salary);

	System.out.println("Finalsalary before tax :" + final_salary);


	if(final_salary>100000)

	tax=10.0/100*final_salary;
	
	else if(final_salary>50000 && final_salary<100000)

	tax=5.0/100*final_salary;
	 
	else

	System.out.println("No tax");

	final_salary-=tax;
	
        System.out.println("Final Salary after tax = " + final_salary);
    }
}
//

class Exam7
{
	public static void main(String args[])
	{
		int experience=4;
		System.out.println((experience>5)?("Bonus Applicable"):("No Bonus"));	
	}
}
