package CollectionFramework;

/*
=> allows duplicate elements
=> maintains insertion order
=> allows multiple null values
=> we can store elements based on index
*/

import java.util.ArrayList;
import java.util.List;

public class ListIntro {
    public static void main(String[] args) {
        List<String> list  = new ArrayList<>();
        list.add(0, "Java");  //0
        list.add(null);  //0   1
        list.add(null); //1  2
        list.add("AZX"); //2 3
        list.add("ABCD");//3
        list.add("OPPP");//4
        list.add("ABCD");//5
        list.add("ABCD"); //6
        list.add("DEF");//7
        list.add("XYZ"); //8
        list.add(null); //9

        System.out.println("get element from List using index "+list.remove(3));   //ABCD
        System.out.println("get element from List using index "+list.get(3));   //ABCD

        System.out.println("List elements "+list);

    }
}
