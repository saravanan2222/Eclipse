package Collections;

import java.util.*;

public class StackClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Integer> st = new Stack<>();
		st.push(1);
		st.push(2);
		st.push(3);
		
		System.out.println(st);
		while(!st.isEmpty())
		{
			System.out.println(st.peek());
			st.pop();
		}
		System.out.println(st);
		
	}

}
