package Collections;

import java.util.*;

public class SetClass {

	public static void main(String[] args) {
		Set<Integer> set = new HashSet<>();
		set.add(10);
		set.add(20);
		set.add(30);
		set.add(10);
		set.add(20);
		set.add(30);
		
		Set<Integer> set1 = new HashSet<>();
		set1.add(10);
		set1.add(20);
		set1.add(50);
		set1.add(60);

		System.out.println(set.containsAll(set1));
		
		set.removeAll(set1);		
		System.out.println(set);

		set.retainAll(set1);
		System.out.println(set);
		
		set.addAll(set1);
		System.out.println(set);
		
		Set<Integer> set2 = new LinkedHashSet<>();
		set2.add(10);
		set2.add(20);
		set2.add(50);
		set2.add(60);
		
		for(int x: set2)
		{
			System.out.print(x + " ");
		}
		System.out.println();
		
		Set<StudentMarks> stMarks = new HashSet<>();
		stMarks.add(new StudentMarks(70, 80));
		stMarks.add(new StudentMarks(54, 23));
		stMarks.add(new StudentMarks(43, 45));
		stMarks.add(new StudentMarks(98, 90));
		stMarks.add(new StudentMarks(43, 32));
		
		System.out.println(stMarks.contains(new StudentMarks(43, 45)));
		
		System.out.println("TreeSet");
		
		Set<StudentMarks> treeset = new TreeSet<StudentMarks>(stMarks);
		
		for(StudentMarks x: treeset)
		{
			System.out.println(x + " ");
		}
		
		NavigableSet<Integer> set3 = new TreeSet<>();
		set3.add(410);
		set3.add(20);
		set3.add(150);
		set3.add(60);
		
		for(Integer x: set3)
		{
			System.out.print(x + " ");
		}
		System.out.println();
		
		System.out.println(set3.ceiling(20));
		System.out.println(set3.floor(20));
		System.out.println(set3.higher(20));
		System.out.println(set3.ceiling(32));
		
	}

}
