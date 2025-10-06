package SDT_Lab1.Exercise1;

public class MySynchronizedList implements MyList {

    private MyList list;

    public MySynchronizedList(MyList list){
        this.list = list;
    }

    @Override
    public void add(int value) {
        list.add(value);
    }   

    @Override
    public int get(int index) {
        return list.get(index);
    }

    @Override
    public String toString() {
        return list.toString();
    }

}     