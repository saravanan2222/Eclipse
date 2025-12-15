package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamTerminalOperations {

	public static void main(String[] args) {
		// Different terminal operations of streams
		
		//1. forEach
		List<Integer> nums = Arrays.asList(2,1,4,6,3,6);
		nums.stream()
			.filter((Integer val) -> val>3)
			.forEach((Integer val) -> System.out.print(val + " "));
		System.out.println();
		
		//2. toArray()
		Integer[] arr2 = nums.stream()
				.filter((Integer val) -> val >=2)
				.toArray(Integer[]::new);
		
		//3. reduce(BinaryOperator<T> accumulator)
		List<Integer> nums2 = Arrays.asList(2,1,4,6,3,6);
		int sum = nums2.stream()
				.reduce((Integer val1, Integer val2) -> val1+val2).get();
		System.out.println(sum);
		
		//4. collect(Collector<T,A,R> collector)
		Stream<String> nameSt1 = Stream.of("HELLO", "EVERYONE", "LEARNING", "STREAMS", "HERE");
		List<String> nameMap = nameSt1.map((String s)-> s.toLowerCase()).collect(Collectors.toList());
		System.out.println(nameMap);
		
		//5. min(Comparator<T> comp) and max(Comparator<T> comp)
		/*
		 * min() provides the element at the left side of the obtained list from the stream
		 *  and max() provides the right side value
 		 */
		
		List<Integer> numsM = Arrays.asList(2,1,4,6,3,6);
		int mini = numsM.stream()
				.filter((Integer val) -> val >2)
				.min((Integer val1, Integer val2) -> val1-val2).get();
				
		System.out.println(mini);
		
		//6. count()
		List<Integer> numsC = Arrays.asList(2,1,4,6,3,6);
		long count = nums.stream()
			.filter((Integer val) -> val>3)
			.count();
		
		System.out.println(count);
		
		//7. anyMatch(Predicate<T> predicate)
		List<Integer> numsA = Arrays.asList(2,1,4,6,3,6);
		boolean anyMatch = numsA.stream()
				.anyMatch((Integer val) -> val >2);
		
		System.out.println(anyMatch);
		
		//8. allMatch(Predicate<T> predicate)
		List<Integer> numsAM = Arrays.asList(2,1,4,6,3,6);
		boolean allMatch = numsAM.stream()
				.allMatch((Integer val) -> val >2);
		
		System.out.println(allMatch);
		
		//9. noneMatch(Predicate<T> predicate)
		List<Integer> numsNM = Arrays.asList(2,1,4,6,3,6);
		boolean noneMatch = numsNM.stream()
				.noneMatch((Integer val) -> val >2);
		
		System.out.println(noneMatch);
		
		//10. findFirst()
		List<Integer> numsFF = Arrays.asList(2,1,4,6,3,6);
		int ff = numsFF.stream()
				.filter((Integer val) -> val >2)
				.findFirst().get();
				
		System.out.println(ff);
		
		//11. findAny() - Finds any random value in the stream
		List<Integer> numsAny = Arrays.asList(2,1,4,6,3,6);
		int fa = numsAny.stream()
				.filter((Integer val) -> val >2)
				.findAny().get();
				
		System.out.println(fa);
		
	}

}
