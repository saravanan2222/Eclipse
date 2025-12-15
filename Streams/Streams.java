package Streams;

import java.util.*;
import java.util.stream.Stream;

public class Streams {

	public static void main(String[] args) {
		/*
		 * Example for a stream with all 3 steps:
		 * 	1. Stream creation
		 *  2. Intermediate operations
		 *  3. Terminal operations
		 */
		
		List<Integer> list = new ArrayList<>();
		list.add(100);
		list.add(200);
		list.add(300);
		list.add(400);
		list.add(500);
		
		long output = list.stream().filter((Integer num) -> num > 200).count();
		System.out.println("Number of integers that have values greater than 200: " + output);
		
		//Different ways to create a stream
		
		//1. From collection:
		List<Integer> collArray = Arrays.asList(10, 20, 30, 40, 50);
		Stream<Integer> streamFromCollection = collArray.stream();
		System.out.println(streamFromCollection.count());
		
		//2. From Arrays
		Integer[] intArray = {100, 200, 300, 400, 500, 600};
		Stream<Integer> streamFromInteger = Arrays.stream(intArray);
		System.out.println(streamFromInteger.count());
		
		//3. From static method
		Stream<Integer> streamFromStaticMethod = Stream.of(10, 20, 30, 40, 50, 60, 70);
		System.out.println(streamFromStaticMethod.count());
		
		//4. From stream builder
		Stream.Builder<Integer> streamBuilder = Stream.builder();
		streamBuilder.add(100).add(200).add(300).add(400);
		Stream<Integer> streamFromBuilder = streamBuilder.build();
		System.out.println(streamFromBuilder.count());
		
		//5. From stream iterate
		Stream<Integer> streamFromIterate = Stream.iterate(100, (Integer n) -> n+100).limit(15);
		System.out.println(streamFromIterate.count());
		
		
		
	}

}
