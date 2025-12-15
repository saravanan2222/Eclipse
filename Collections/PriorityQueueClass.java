package Collections;

import java.util.*;

public class PriorityQueueClass {

	public static void main(String[] args) {
		//PriorityQueue<Integer> pq = new PriorityQueue<>(new MyCustomComparator());
		PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> (b-a));
		//Declaring both the ways are same one is custom comparator class and another is lambda expression.
		
		pq.offer(0);
		pq.offer(2);
		pq.offer(100);
		pq.offer(1);
		System.out.println(pq);
		
		List<Integer> top2 = new ArrayList<>();
		int index = 0;
		
		while(!pq.isEmpty())
		{
			if(index == 2) 
			{
				break;
			}
			top2.add(pq.poll());
			index++;
		}
		
		System.out.println(top2);
		System.out.println(pq);
		
		// Getting top3 students according to their maths marks.
		List<StudentMarks> top3 = new ArrayList<>();
		List<StudentMarks> stMarks = new ArrayList<>();
		stMarks.add(new StudentMarks(70, 80));
		stMarks.add(new StudentMarks(54, 23));
		stMarks.add(new StudentMarks(43, 45));
		stMarks.add(new StudentMarks(98, 90));
		stMarks.add(new StudentMarks(43, 32));
		
		PriorityQueue<StudentMarks> spq = new PriorityQueue<StudentMarks>(stMarks);
		
		while(!spq.isEmpty())
		{
			if(index == 3)
			{
				break;
			}
			top3.add(spq.poll());
			index++;
		}
		
		System.out.println(spq);
		
	}

}
