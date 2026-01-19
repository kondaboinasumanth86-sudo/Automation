package OOPS;

public class Employee {

	int EmpId;
	String Ename;
	String Ejob;
	int Esal;
	
	Employee(String Ename,int EmpId,String Ejob,int Esal)
	{
		this.Ename = Ename;
		this.EmpId = EmpId;
		this.Ejob = Ejob;
		this.Esal = Esal;
		
	}
	
	void Display()
	{
		System.out.println("Employee Id is : " +  EmpId);
		System.out.println("Employee Name is : " +  Ename);
		System.out.println("Employee job is : " +  Ejob);
		System.out.println("Employee sal is : " +  Esal);
	}
	  
	void show()
	{
		System.out.println("Next Empolyee  data is :");
	}
	public static void main(String[] args) {
		Employee Emp1=new Employee("sumanth",1234,"test enginer",230000);
		Emp1.Display();
		Emp1.show();
		
		Employee Emp2=new Employee("Raji",123456,"python developer",250000);
		Emp2.Display();
		Emp2.show();
		
		Employee Emp3=new Employee("sri",1234,"java developer",260000);
		Emp3.Display();
		Emp3.show();
		
	}

}
