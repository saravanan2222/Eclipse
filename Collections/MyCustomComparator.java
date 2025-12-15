package Collections;

import java.util.Comparator;

public class MyCustomComparator implements Comparator<Integer>{

	@Override
	public int compare(Integer o1, Integer o2) {
//		System.out.println("Method is called!!!");
		return o2 - o1;
	}
	
}
