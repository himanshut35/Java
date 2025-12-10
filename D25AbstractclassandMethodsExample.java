package JavaDemos;

abstract class Animal{ // rule is set up here like if any class wants to use this  class ,
	                    //it will ahve to implement the method according to the requirement
	abstract void speak();
}

class Dog extends Animal{
	void speak() {
		System.out.println("Bark");
	}
}

class Cat extends Animal{
	void speak() {
		System.out.println("Meow");
	}
}

public class D25AbstractclassandMethodsExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog d1=new Dog();
		d1.speak();
		
		Cat c1=new Cat();
		c1.speak();

	}

}
