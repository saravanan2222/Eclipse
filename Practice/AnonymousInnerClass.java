package Practice;

public class AnonymousInnerClass {

	public static void main(String[] args) {
		/*
		 * anonymous class = an inner class without a name 
		 * only a single object is created from one
		 * The object may have “extras” or "changes"
		 * and no need to create a separate innerclass
		 * when it only need it once.
		 * Helps us to avoid cluttering code with a class name
		 * 
		 * Syntax is similar to a constructor,
		 * except that there is also a class definition
		 * within a block of code.  
		 * GREAT FOR LISTENERS		
		 */
		
		Greetings greet = new Greetings();
		greet.Welcome();
		
		
		// Anonymous inner class
		Greetings greet1 = new Greetings() {
		
			@Override
			public void Welcome()
			{
				System.out.println("Overridden the greetings!!!");
			}
		};
		
		greet1.Welcome();
	}
}
