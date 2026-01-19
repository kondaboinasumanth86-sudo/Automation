package OOPS;
 class animal{
	 void eat(){
		System.out.println("animal is eating");
	 }
 }
  class Dog extends animal {
	  void bark() {
		  System.out.println("Dog barks bow");
		  
	  }
	  
  }
public class Inheritance {

	public static void main(String[] args) {
		Dog obj = new Dog();
		obj.eat();
		obj.bark();

	}

}
