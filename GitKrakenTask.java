public class GitKrakenTask
{
	public static void main(String[] args)
	{
		Runnable countThread = new CountThread();
		Thread[] arr = new Thread[1000];
		for(int i = 0; i<arr.length; i++)
			arr[i] = new Thread(countThread);

		arr[0].start();
	}
}

class CountThread implements Runnable {
	private int count;
	public void run()
	{
		while(count!=1000000)
			count++;
	}
}