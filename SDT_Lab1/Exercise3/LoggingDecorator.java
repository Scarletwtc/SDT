package SDT_Lab1.Exercise3;

import SDT_Lab1.Exercise1.MyList;

public class LoggingDecorator implements MyList {
    private final MyList wrapped;

    public LoggingDecorator(MyList wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void add(int value) {
        System.out.println(value + " was added to the list");
        wrapped.add(value);
    }

    @Override
    public int get(int index) {
        return wrapped.get(index);
    }
}


