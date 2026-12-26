package Threading;

public class IntroToMultiThread implements Runnable{

    int b = 0;

    public static void main(String[] args) {
        IntroToMultiThread runnable =  new IntroToMultiThread();

        Thread thread1 = new Thread(runnable);
        thread1.setName("Thread1");
        thread1.start();  //Runnable    OS scheduler

        Thread thread2 = new Thread(runnable);
        thread2.setName("Thread2");
        thread2.start(); //Runnable
    }

    @Override
    public void run() {

        //this means current thread/object

        /*synchronized (this){
            for (int i = 0; i < 3; i++){
                System.out.println("Counter is "+i +" Currently executing thread "+Thread.currentThread().getName());
            }
        }*/
        //Thread1
        //Thread2
        synchronized (this){   // thread is taking lock on the current Object
            this.b++;  // b=0  b=1
            System.out.println("value of b is "+ b +" accessed by thread "+Thread.currentThread().getName());  //  1 2
        }

        System.out.println("=================================");

        int a = 0;
        a++;    //
        System.out.println("value of a is "+a);  //1   1


    }
}
