class Employee
{
	int id = 101;
	String firstName = "akash";
	String lastName = "hegadi";
	String email = "akash@gmail.com";
	String desc = "CEO";
	double salary = 1200000;

	public static void main(String[] args)
	{
		Employee e1 = new Employee();
		System.out.println("emp id : " + e1.id); 
		System.out.println("emp first name : " + e1.firstName); 
		System.out.println("emp last name : " + e1.lastName); 
		System.out.println("emp email  : " + e1.email); 
		System.out.println("emp desc : " + e1.desc); 
		System.out.println("emp salary : " + e1.salary);
	}
} 
