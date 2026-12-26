package Threading;

interface A{
    void a();

    void b();
}

public class AnonymousClass implements A{
    @Override
    public void a() {
        System.out.println("implemented A method");
    }

    @Override
    public void b() {
        System.out.println("implemented B method");
    }

    public static void main(String[] args) {
        AnonymousClass obj =new AnonymousClass();
        obj.a();
        obj.b();
    }
}

class AnonymousTest {

    public static void main(String[] args) {
        A a = new A() {
            @Override
            public void a() {
                System.out.println("implemented A method Anonymously");
            }

            @Override
            public void b() {
                System.out.println("implemented B method Anonymously");
            }
        };

        a.a();
        a.b();
    }
}







