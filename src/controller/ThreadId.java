package controller;

public class ThreadId extends Thread {

	/*
	 * extends Thread
	 * run()
	 * Passagens de parâmetro por construtor de classes
	 */
	public ThreadId() {
		super();
	}
	
	@Override
	public void run() {
		// TODO operação da thread
		// super.run();
		//int tid = getId();
		int tid = (int) threadId();
		System.out.println("#" + tid);
	}
	
}
