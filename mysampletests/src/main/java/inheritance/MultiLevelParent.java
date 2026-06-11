package inheritance;

public class MultiLevelParent extends MultiLevelGrandParent{

	/*
	 * public static void main(String[] args) { // TODO Auto-generated method stub
	 * MultiLevelParent obj1=new MultiLevelParent();
	 * System.out.println(obj1.display("Urmila"));
	 * 
	 * }
	 */
	
	int a,b;
	public int multiply(int a, int b)
	{
		int c=a*b;
		System.out.println("Multiplication is "+c);
		return c;
	}

}
