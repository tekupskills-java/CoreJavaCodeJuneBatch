package Threading;


public class ThreadCreation1 extends  Thread {
    //

    public static void main(String[] args) throws CloneNotSupportedException {

        ThreadCreation1 thread1 = new ThreadCreation1();

        /*if(thread1 instanceof Cloneable){
            System.out.println("JVM will let us clone the Object");
        } else {
            System.out.println("As thread1 is not an instance of Cloneable interface,JVM will not let us clone the Object");
        }*/

        ThreadCreation1 obj = (ThreadCreation1) thread1.clone();  //



        //JVM does something internally
        //instanceof  ===>

        System.out.println("????");   //

    }
}
