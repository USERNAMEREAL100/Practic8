public class ArrayNode {

    int[] data;
    int count;

    ArrayNode next;
    ArrayNode prev;

    public ArrayNode(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be > 0");
        }

        data = new int[capacity];
        count = 0;
    }

    public boolean isFull() {
        return count == data.length;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int capacity() {
        return data.length;
    }
}