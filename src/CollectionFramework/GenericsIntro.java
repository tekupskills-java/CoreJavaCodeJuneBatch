package CollectionFramework;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class GenericsIntro {

   static void test(Integer a){

    }

    public static void main(String[] args) {

       test(100);
        //reference of Interface = actual implementation class

        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("2312");
        list.add("Test");
      /*  list.add(1323);
        list.add(12123123213.989);*/

      //  sum(list);


        List list1 = new ArrayList();
        list1.add("Java");
        list1.add("2312");
        list1.add(true);
        list1.add(1323);
        list1.add(12123123213.989);


        List<Integer> integerList = new ArrayList<>();
        integerList.add(100);
        integerList.add(100);
        integerList.add(100);
        integerList.add(100);

        sumUpperBound(integerList);


        List<Long> longList = new ArrayList<>();
        longList.add(100232343l);
        longList.add(10024432343l);
        longList.add(10534530232343l);
        longList.add(1005334232343l);

        sumUpperBound(longList);

        List<Object>  objectList = new ArrayList<>();
        objectList.add(new Object());
        objectList.add(new Object());
        objectList.add(new Object());
        objectList.add(new Object());

        sumLowerBound(objectList);
    }

    public static double sumUpperBound(List<? extends Number> list) {
        double total = 0;
        for (Number n : list) {
            total += n.doubleValue(); // Safe to read as Number
        }
        // list.add(10); // Compile error! Could be a List<Double>
        return total;
    }

    public static double sumLowerBound(List<? super Number> list) {
        double total = 0;
       /* for (Object n : list) {
            total += n.doubleValue(); // Safe to read as Number
        }*/
        // list.add(10); // Compile error! Could be a List<Double>
        return total;
    }


}
