package Threading;

public class ThreadLifeCycle extends Thread{

    //starvation   ===>

    public static void main(String[] args) {
        ThreadLifeCycle  thread1 = new ThreadLifeCycle();  //New Thread Object
        thread1.setName("Thread-1");
        thread1.start(); //Runnable

        if(thread1 instanceof Thread){

        }

        thread1.setPriority(1);
       // thread.start(); //

        ThreadLifeCycle  thread2 = new ThreadLifeCycle();  //New Thread Object
        thread2.setName("Thread-2");
        thread2.start(); //Runnable
        thread2.setPriority(10);

        //thread1.stop();
        //thread.run();

    }

    @Override
    public void run() {
        //Running state
        System.out.println("inside run method "+Thread.currentThread().getName());

        try {
            Thread.sleep(1000);    //Blocked state
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
