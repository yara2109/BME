package Methods;

public class Method_3 {
	void meth3(String fname,String lname) {
		System.out.println(fname+lname);
	}

	public static void main(String[] args) {
		Method_3 obj=new Method_3();
		obj.meth3("ASWIN","AKALYA");
		Method_3 n=new Method_3();
		n.meth3("SELVI","AYYAPPAN");
		Method_3 g =new Method_3();
		g.meth3(null, null);

	}

}
