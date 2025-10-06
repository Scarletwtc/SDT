package SDT_Lab1.Exercise1;

public class MyArrayList implements MyList{
    private int[] array;
    private int size;
    private static final int DEFAULT = 10;

    public MyArrayList() {
        array = new int[DEFAULT];
        size = 0;
    }

    @Override
    public void add(int value) {
        if (size == array.length) {
            resize();
        }
        array[size++] = value;
    }

    @Override
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return array[index];
    }

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("[");
		for (int i = 0; i < size; i++) {
			builder.append(array[i]);
			if (i < size - 1) {
				builder.append(", ");
			}
		}
		builder.append("]");
		return builder.toString();
	}

    private void resize() {
        int[] newarray = new int[size];
        System.arraycopy(array, 0, newarray, 0, size);
        array = newarray;
    }

}
