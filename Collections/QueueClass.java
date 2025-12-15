package Collections;

import java.util.*;

public class QueueClass {
	public static void main(String[] args)
	{
		
		//FIFO queue
		Queue<Integer> q = new LinkedList<>();
		q.offer(2);
		q.offer(3);
		q.offer(4);
		q.offer(5);
		
		System.out.println(q.peek());
		System.out.println(q.poll());
		System.out.println(q.peek());
		System.out.println(q.isEmpty());

	}
}
