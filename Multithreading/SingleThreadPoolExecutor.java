package Multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadPoolExecutor {
	
	public static void main(String[] args) {
		try(ExecutorService service = Executors.newSingleThreadExecutor())
		{
			for(int i = 0; i < 5; i++)
			{
				service.execute(new Task(i));
			}
		}
	}
}

class Task implements Runnable
{
	private final int taskId;
	
	public Task(int taskId)
	{
		this.taskId = taskId;
	}
	
	@Override
	public void run() {
		System.out.println(taskId + " is executed in thread-1 pool-1");
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
}