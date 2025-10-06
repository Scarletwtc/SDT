package SDT_Lab1.Exercise1;

public class MyLinkedList implements MyList {
    private Node head;
    private int size;
    private static class Node {
        int value;
        Node next;
        Node(int value) {
            this.value = value;
        }
    }
    
    @Override
    public void add(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    @Override
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }                               
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.value;
    }

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("[");
		Node current = head;
		while (current != null) {
			builder.append(current.value);
			current = current.next;
			if (current != null) {
				builder.append(", ");
			}
		}
		builder.append("]");
		return builder.toString();
	}


}