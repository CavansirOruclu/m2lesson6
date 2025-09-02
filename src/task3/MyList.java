package task3;

import java.util.Arrays;
class MyList<T> {
    private Object[] list;
    private int size;

    public MyList() {
        list = new Object[10];
        size = 0;
    }

    public void add(T element) {
        if (size == list.length) {
            list = Arrays.copyOf(list, list.length * 2);
        }
        list[size++] = element;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index is incorrect " + index);
        }
        return (T) list[index];
    }

    public int size() {
        return size;
    }
}
