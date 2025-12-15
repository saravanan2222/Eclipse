package Multithreading;

public class Synchronization {
	private static int counter = 0;
	
	public static synchronized void increment()
	{
		counter++;
	}
	
	public static void main(String[] args) {
		long curr = System.currentTimeMillis();
		
		Thread one = new Thread(()-> {
			for(int i = 0;i < 10000; i++)
			{
				increment();
			}
		});
		
		Thread two = new Thread(()-> {
			for(int i = 0;i < 10000; i++)
			{
				increment();
			}
		});
		
		one.start();
		two.start();
		
		try {
			one.join();
			two.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println(counter);
		System.out.println(System.currentTimeMillis() - curr);
		
	}

}

/**
 * 1. Load
 * 2. Increment
 * 3. Set back the value
 * 
 * counter = 0; incrementValue = 1; Setting back the value to counter = 1 <-- Thread1
 * counter = 0; incrementValue = 1; Setting back the value to counter = 1 <-- Thread2 [but this is supposed to be 2]
 * 
 */
