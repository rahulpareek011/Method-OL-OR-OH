package methodseg;

//method overloading-> same name same return type but different parameter
class A{
	void m1() {
		System.out.println("default method");
	}
	
	void m1(int a) {
		System.out.println("parameterized method");
	}
	
	void m1(int a , int b) {
		System.out.println("multiple parametrized method");
	}
}
//method overloading complete


//method overriding -> at runtime + nonStatic methods
class B{
	void mo1() {
		System.out.println("method from parent Class b");
	}
}
class C extends B{
	void mo1() {
		System.out.println("method from child Class c");
	}
}
//method overriding complete


//method hiding -> at compile time + static methods
class E{
	//static method
	static void mh1(){
		System.out.println("parent static method");
	}
}
class F extends E{
	static void mh1() {
		System.out.println("child static method");
	}
}
//method hiding complete


public class Test {
	public static void main(String[] args) {
		//method overloading
		System.out.println("METHOD OVERLOADING");
		A a1 = new A();
		a1.m1(); //default method will be called 
		a1.m1(10);//parameterized method will be called
		a1.m1(12,22);//multiple parameterized method will be called
		
		System.out.println();
		System.out.println("******************************");
		System.out.println();
		
		//method overriding
		System.out.println("METHOD OVERRIDING");
		B b1 = new C(); //object type matter (runtime)
		b1.mo1();
		
		System.out.println();
		System.out.println("******************************");
		System.out.println();

		
		//method hiding
		System.out.println("METHOD HIDING");
		E e1 = new F(); //reference type matter(compile time)
		e1.mh1();
		
	}
}
