package Streams;

import java.util.*;
import java.util.stream.*;

public class StreamIntermediateOperations {

	public static void main(String[] args) {
		// Types of intermediate operations in streams
		
		//1. filter(Predicate<T> predicate)
		Stream<String> nameSt = Stream.of("HELLO", "EVERYONE", "LEARNING", "STREAMS", "HERE");
		List<String> name = nameSt.filter((String s)-> s.length() <= 5).collect(Collectors.toList());
		System.out.println(name);
		
		//2. map(Function<T,R> mapper)
		Stream<String> nameSt1 = Stream.of("HELLO", "EVERYONE", "LEARNING", "STREAMS", "HERE");
		List<String> nameMap = nameSt1.map((String s)-> s.toLowerCase()).collect(Collectors.toList());
		System.out.println(nameMap);
		
		//3. flatMap(Function<T,Stream<R>> mapper)
		List<List<String>> stList = Arrays.asList(
				Arrays.asList("A" ,"B", "C"),
				Arrays.asList("D" ,"E", "F"),
				Arrays.asList("G" ,"H", "I")
		);
		List<String> chars = stList.stream()
				.flatMap((List<String> charL) -> charL.stream()
						.map((String ch) -> ch.toLowerCase()))
				.collect(Collectors.toList());
		
		System.out.println(chars);
		
		//4. distinct()
		Integer arr[] = {1,2,4,5,6,7,8};
		Integer res[] = Arrays.stream(arr)
				.distinct()
				.toArray(Integer[]::new); 	//toArray(size -> new Integer[size])
		System.out.println(Arrays.toString(res));
		
		//5. sorted()
		Integer arr1[] = {3,8,3,6,2,1,0};
		Integer res1[] = Arrays.stream(arr1)
				.sorted()
				.toArray(Integer[]::new);
		System.out.println(Arrays.toString(res1));
		
		//6. peek(Consumer<T> action)
		List<Integer> nums = Arrays.asList(2,1,4,6,3,6);
		List<Integer> resnum = nums.stream()
				.filter((Integer val) -> val>2)
				.peek((Integer i) -> System.out.println(i))
				.collect(Collectors.toList());
		
		System.out.println(resnum);
		
		//7. limit(long size)
		Integer arrl[] = {3,8,3,6,2,1,0};
		Integer resl[] = Arrays.stream(arrl)
				.limit(4)
				.toArray(Integer[]::new);
		System.out.println(Arrays.toString(resl));
		
		//8. skip(long n)
		Integer arrs[] = {3,8,3,6,2,1,0};
		Integer ress[] = Arrays.stream(arrs)
				.skip(4)
				.toArray(Integer[]::new);
		System.out.println(Arrays.toString(ress));
		
		//9. mapToInt(Function<T> mapper)
		List<String> numsI = Arrays.asList("2","1","4","6","3","6");
		int resI = numsI.stream().mapToInt((String val) -> Integer.parseInt(val)).sum();
		System.out.println(resI);
		
		//10. mapToDouble(Function<T> mapper)
		List<String> numsD = Arrays.asList("2.4","1.7","4.3","6.6","3.6","6.7");
		double resD = numsD.stream().mapToDouble((String val) -> Double.parseDouble(val)).sum();
		System.out.println(resD);
		
		//11. mapToLong(Function<T> mapper)
		List<String> numsL = Arrays.asList("24234343443","14454576767","46434454","676655434","36756543423","686553434");
		double resL = numsL.stream().mapToLong((String val) -> Long.parseLong(val)).sum();
		System.out.println(resL);
		
		
		
		//Why stream is called Lazy
		/*
		 * The peek function does not work here if the terminal operation "collect" function is not called.
		 * This is because the only after reaching the terminal operation, the stream gets triggered.
		 */

		List<Integer> numsEx = Arrays.asList(2,1,4,6,3,6);
		Stream<Integer> st = numsEx.stream()
				.filter((Integer val) -> val>2)
				.peek((Integer val) -> System.out.println(val)); //It is not printed as the terminal operation is not yet triggered.
		
		List<Integer> resEx = st.collect(Collectors.toList());		
		System.out.println(resEx);
		
		System.out.println();
		System.out.println("Sequence of stream operations example: ");
		//Sequence of stream operations
		/*
		 * This result shows that all the numbers in the stream does not processing at each level,
		 * instead they individually go till the last possible level.
		 * In this example all the elements goes till sorted as this operation needs all the elements in the stream to work.
		 */
		
		List<Integer> numbers = Arrays.asList(2,1,4,6,3,6);
		List<Integer> finalNumbers = numbers.stream()
				.filter((Integer val) -> val>3)
				.peek((Integer val) -> System.out.println("After filter: " + val))
				.map((Integer val) -> (val*-1))
				.peek((Integer val) -> System.out.println("After mapping: " + val))
				.sorted()
				.peek((Integer val) -> System.out.println("After sorting: " + val))
				.collect(Collectors.toList());
		
		System.out.println(finalNumbers);
	} 

}
