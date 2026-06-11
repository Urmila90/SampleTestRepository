package inheritance;

public class SingleChild extends SingleParent{

	public static void main(String[] args) {
		SingleChild obj1=new SingleChild();
		obj1.display();
		
		SingleChild obj2=new SingleChild();
		obj2.display2(10, 1);
	}

}
