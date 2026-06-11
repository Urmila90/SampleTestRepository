package inheritance;

public class MultiLevelChild extends MultiLevelParent{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MultiLevelChild obj1=new MultiLevelChild();
		System.out.println(obj1.display("Urmila"));
		
		//MultiLevelChild obj2=new MultiLevelChild();  //correct
		//System.out.println(obj2.multiply(2, 5));

		System.out.println(obj1.multiply(2, 5));

	}
	}


