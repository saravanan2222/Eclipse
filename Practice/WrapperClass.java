package Practice;

public class WrapperClass {

	public static void main(String[] args) {

		/*
		 * One thing to note is direct equality (==) comparison of Wrapper Integer type will only work for values in range -128 to 127 
		 * because java caches this range of values in Integer cache and any Integer object instantiated will use references from this pool. 
		 * If you try comparing Integer a = 128, Integer b = 128, a==b will give false, because now they point to separate memory locations. 
		 * Hence always use .equals() for non primitive data type value comparison.
		 */
		
		Integer a = 128;
		Integer b = 128;
		System.out.println(a == b);
		System.out.println(a.equals(b));
		
		System.out.println();
		
		Integer c = 35;
		Integer d = 35;
		System.out.println(c == d);
		System.out.println(c.equals(d)); 

	}

}
