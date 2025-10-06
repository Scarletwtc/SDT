package SDT_Lab1.Exercise3;

import SDT_Lab1.Exercise1.ListType;
import SDT_Lab1.Exercise1.MyList;

public class Main {
    public static void main(String[] args) {
        MyList base = SDT_Lab1.Exercise1.MyList.getList(ListType.Array);
        LoggingDecorator loggedList = new LoggingDecorator(base);

        loggedList.add(5);
        loggedList.add(10);

        System.out.println("First element: " + loggedList.get(0));
    }
}


