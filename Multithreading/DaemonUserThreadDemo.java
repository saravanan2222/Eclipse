package Multithreading;

public class DaemonUserThreadDemo {

	public static void main(String[] args) {
		Thread tOne = new Thread(new DaemonHelper());
		Thread tTwo = new Thread(new UserThreadHelper());
		
		tOne.setDaemon(true);
		
		tOne.start();
		tTwo.start();
	}
}

class DaemonHelper implements Runnable
{

	@Override
	public void run() {
		int count = 0;
		while(count < 5000)
		{
			try 
			{
				Thread.sleep(1000);
			}
			catch (InterruptedException e)
			{
				throw new RuntimeException(e);
			}
			System.out.println("Daemon helper thread running...");
			count++;
		}
		
	}	
}

class UserThreadHelper implements Runnable
{

	@Override
	public void run() {
		try
		{
			Thread.sleep(5000);
		}
		catch(InterruptedException e)
		{
			throw new RuntimeException(e);
		}
		System.out.println("User helper thread running...");
	}
	
}