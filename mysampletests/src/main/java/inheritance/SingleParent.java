package inheritance;

public class SingleParent {
	int age=10; //instance variable
	int a,b;
	public void display()
	{
		System.out.println("Age is: "+age);
	}
	public void display2(int a, int b)
	{
		this.a=a;
		this.b=b;
		int c=a+b; // c is a local variable
		System.out.println("Values are a= "+a + "and b= "+b);
		System.out.println("The sum is "+c);

	}

}
