package Collections;

import java.util.*;

public class ListClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l1 = new ArrayList<>();
		l1.add(1);
		l1.add(2);
		l1.add(3);
		l1.add(4);
		
//		System.out.println(l1.set(1, 50));
		
//		List<Integer> l2 = new ArrayList<>(l1); - On creating like this, modifying l2 does not reflect in l1.
		List<Integer> l2 = new ArrayList<>();
		l2.addAll(l1);
		l2.add(5);
		l2.add(6);
		l2.add(7);
	
		System.out.println("List1: " + l1);
		System.out.println("List2: " + l2);
		System.out.println("Size of l1: " + l1.size());
		l1.add(2);
		System.out.println(l1.indexOf(3));
		System.out.println(l1.lastIndexOf(2));
		
		
		List<Integer> l3 = l1.subList(1, 3); // On creating sublist, modifying l3 will reflect in l1.
		l3.set(1, 50);
		System.out.println("List3: " + l3);
		System.out.println("List1: " + l1);
		
		// Using enhanced for-each loop
//		for(int x: l1)
//			System.out.println(x);
		
		List<Integer> ll = new LinkedList<>();
		ll.addAll(l2);
		
		ListIterator<Integer> iterator = ll.listIterator();
		System.out.println(iterator.next());
		System.out.println(iterator.next());
		System.out.println(iterator.previous());
		
		// next => return list[index++]
		// previous => return list[--index]
		
		
		Integer[] arr = l1.toArray(new Integer[0]); //Way to convert arraylist to normal array.
		for(int x: arr)
			System.out.print(x + " ");
	}

}
