package Threading;

abstract class ParentAbstract{
    abstract int add(int a, int b);
}

interface Multiple{
    double multiply(int a,int b);
}

public class AnonymousAbstract {

    void test(){
        Multiple multiple = new Multiple() {
            @Override
            public double multiply(int a, int b) {
                int result = a *b;
                System.out.println("implemented abstract method Anonymously "+result);
                return result;
            }
        };

        multiple.multiply(10, 20);

        ParentAbstract parentAbstract = new ParentAbstract() {
            @Override
            int add(int a, int b) {
                int result = a + b;
                System.out.println("implemented abstract method Anonymously "+result); //300
                return result;
            }
        };
        parentAbstract.add(100, 200);

        ParentAbstract parentAbstract1 = new ParentAbstract() {
            @Override
            int add(int a, int b) {
                int result = a + b + 1000;
                System.out.println("implemented abstract method Anonymously plus 1000 "+result); //1300
                return result;
            }
        };
        parentAbstract1.add(100, 200);

    }

    public static void main(String[] args) {
        AnonymousAbstract obj = new AnonymousAbstract();
        obj.test();
     /*   int result  = parentAbstract.add(100, 200);
        System.out.println(result);*/
    }
}


