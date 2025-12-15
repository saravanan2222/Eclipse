package generics;
import java.util.*;

public class wildcard {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> listInt = new ArrayList<>();
		printList(listInt);
	}
	
	public static void printList(List<?> list)
	{
		System.out.println("List iterator");
	}
}