package SDT_Lab1.Exercise1;

public interface MyList {
    void add(int value);
    int get(int index);
    static MyList getList(ListType type) {
        switch (type) {
            case Array:
                return new MyArrayList();
            case Linked:
                return new MyLinkedList();
            case Synchronized:
                return new MySynchronizedList(new MyArrayList());
            default:
                throw new IllegalArgumentException("Unknown list type: " + type);
        }  
    }
}