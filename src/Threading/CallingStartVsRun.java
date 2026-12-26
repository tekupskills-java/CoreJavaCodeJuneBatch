package Threading;

public class CallingStartVsRun extends Thread{

    public static void main(String[] args) {
        CallingStartVsRun thread1 = new CallingStartVsRun();  //
        thread1.start();  //implicitly calls run method
        thread1.start();
       // thread1.run();  //

        CallingStartVsRun thread2 = new CallingStartVsRun();
       // thread2.start();  //implicitly calls run method
        thread2.run();    //whenever we call run method directly, JVM treat is as normal method and won't create a separate stack
        thread1.show();
        thread2.show();
    }


    @Override
    public void run() {
        test();
    }

    void test(){
        System.out.println("test method called from run method ");
    }

    void m1(){
        System.out.println();
    }


    void show(){
        System.out.println("show method called from main method");
    }
}



class MainThread {

    public static void main(String[] args) {
        System.out.println("name of thread created by Java "+Thread.currentThread().getName());    //
    }
}