package CollectionFramework;

import java.util.ArrayList;
import java.util.List;

public class LowerBound {

    public static void main(String[] args) {
        List<B1> b1List = new ArrayList<>();
        b1List.add(new B1());
        b1List.add(new B1());
        b1List.add(new B1());
        b1List.add(new B1());

        test(b1List);

        List<B2> b2List = new ArrayList<>();
        b2List.add(new B2());
        b2List.add(new B2());
        b2List.add(new B2());
        b2List.add(new B2());
        test(b2List);

        List<B4> b4List = new ArrayList<>();
        b4List.add(new B4());
        b4List.add(new B4());
        b4List.add(new B4());
        b4List.add(new B4());
       // test(b4List);   //
    }

   static void test(List<? super B3> list){

    }
}

class B1 {

    public B1() {
    }
}

class B2 extends B1{

    public B2() {
    }
}

class B3 extends B2{

    public B3() {
    }
}

class B4 extends B3{

}