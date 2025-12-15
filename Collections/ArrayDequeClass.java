package Collections;

import java.util.*;

public class ArrayDequeClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Acts like stack - LIFO
		Deque<Integer> dq = new ArrayDeque<>();
		dq.offerFirst(1);
		dq.offerFirst(2);
		dq.offerFirst(3);
		dq.offerFirst(4);
		
		System.out.println(dq);
		while(!dq.isEmpty())
		{
			System.out.println(dq.peek());
			dq.pop();
		}
		System.out.println(dq);
	}

}
