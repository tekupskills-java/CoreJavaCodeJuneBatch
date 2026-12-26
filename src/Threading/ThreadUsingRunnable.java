package Threading;

public class ThreadUsingRunnable implements Runnable {

    public static void main(String[] args) {
      //using extending Thread class
      /*  ThreadLifeCycle  thread1 = new ThreadLifeCycle();  //New Thread Object
        thread1.start(); //Runnable*/

        ThreadUsingRunnable obj = new ThreadUsingRunnable();  //we got instance of Runnable
        //obj.start();
       /* if(obj instanceof Runnable){

        }*/

        Thread thread1 = new Thread(obj); // then we passed that runnable reference to Thread class constructor, which gave us instance of Thread
        thread1.start();

       /* if(thread1 instanceof Thread){

        }*/

        Thread thread2 = new Thread(obj);
        thread2.start();
    }

    @Override
    public void run() {
        System.out.println("inside run method ");
    }
}
