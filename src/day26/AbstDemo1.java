package day26;
abstract class Animal{
	
	abstract void makeSound(); 
		void describe()
		{
			System.out.println("this is abstract Animal class");
		}
	}

class Cat extends Animal{
@Override
	void makeSound() {
		
		System.out.println("meow");
	}
}
class Dog extends Animal{
@Override
   void makeSound() {
	System.out.println("bow-bow");
}
}
class Bird extends Animal{
@Override
void makeSound() {
	
}
}
class Crow extends Bird{
	@Override
    void makeSound() {
        System.out.println("caw");
    }
}







public class AbstDemo1 {
  public static void main(String[] args) {
	//Animal a1=new Animal
	  Animal a1=new Cat();
	  a1.makeSound();
	  a1=new Dog();
	  a1.makeSound();
	  Bird c1=new Crow();
	  System.out.println(c1 instanceof Bird);
	  System.out.println(c1 instanceof Animal);
			  
}
}
