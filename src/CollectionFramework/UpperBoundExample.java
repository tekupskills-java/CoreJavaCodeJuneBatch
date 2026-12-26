package CollectionFramework;

import java.util.List;

public class UpperBoundExample {

    void test(List<? extends  A1> list){

    }

}

class A1 {

}

class A2 extends  A1 {

}


class A3 extends  A1 {

}