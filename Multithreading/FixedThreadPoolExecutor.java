package Multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FixedThreadPoolExecutor {
	
	public static void main(String[] args) {
		try(ExecutorService service = Executors.newFixedThreadPool(2))
		{
			for(int i = 0; i < 7; i++)
			{
				service.execute(new Work(i));
			}
		}
	}
}

class Work implements Runnable
{
	private final int workId;
	
	public Work(int workId)
	{
		this.workId = workId;
	}
	
	@Override
	public void run() {
		System.out.println(workId + " is executed in " + Thread.currentThread().getName());
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
}