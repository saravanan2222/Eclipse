package Multithreading;

public class RunnableThreadExample {

	public static void main(String[] args) {
		Thread tOne = new Thread(new ThreadOne());
		Thread tTwo = new Thread(new ThreadTwo());
		Thread tThree = new Thread(() -> {
			for(int i = 0; i<10; i++)
			{
				System.out.println("Thread Three  : " + i);
			}
		});

		tOne.start();
		tTwo.start();
		tThree.start();
	}

}

class ThreadOne implements Runnable
{
	@Override
	public void run() {
		for(int i = 0; i<10; i++)
		{
			System.out.println("Thread One  : " + i);
		}
		
	}
}

class ThreadTwo implements Runnable
{
	@Override
	public void run() {
		for(int i = 0; i<10; i++)
		{
			System.out.println("Thread two  : " + i);
		}
		
	}
}
