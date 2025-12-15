package Streams;

import java.util.*;

public class ParallelStream {

	public static void main(String[] args) {
		/*
		List<Integer> numbers = Arrays.asList(11,23,43,21,41,12,32,12,54,43,32,65,32,43,25,76,43);
		
		//Sequential processing
		long sequentialProcessingStartTime = System.currentTimeMillis();
		
		numbers.stream()
			.map((Integer val) -> val*val)
			.forEach((Integer val) -> System.out.print(val + " "));
		
		System.out.println();
		System.out.println("Sequential processing time: " + (System.currentTimeMillis() - sequentialProcessingStartTime) + " milliSecond");
		
		System.out.println();
		
		//Parallel processing
		long parallelProcessingStartTime = System.currentTimeMillis();
		
		numbers.parallelStream()
			.map((Integer val) -> val*val)
			.forEach((Integer val) -> System.out.print(val + " "));
		
		System.out.println();
		System.out.println("Parallel processing time: " + (System.currentTimeMillis() - parallelProcessingStartTime) + " milliSecond");
		*/
		
		List<Integer> numbers = new Random()
		        .ints(10_000_000, 1, 100)
		        .boxed()
		        .toList();

		long seqStart = System.nanoTime();
		numbers.stream().map(val -> val * val).count();
		System.out.println("Sequential: " + (System.nanoTime() - seqStart) + " ns");

		long parStart = System.nanoTime();
		numbers.parallelStream().map(val -> val * val).count();
		System.out.println("Parallel: " + (System.nanoTime() - parStart) + " ns");


	}

}
