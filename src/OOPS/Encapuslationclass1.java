package OOPS;

public class Encapuslationclass1 {
	//Variable declared as private
	//this private variables can only be accessed by public methods of class
	private int age;
	private String name;
	//Getter method to access private variable 
	public int getAge() {
		return age;
		
	}
	public String getname() {
		return name;
	}
	//setter method to access private variable
	 public void setage(int inputAge) {
		 age=inputAge;
	 }
	 public void setName(String inputName) {
		 name=inputName;
	 }
}

	