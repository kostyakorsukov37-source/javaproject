import java.util.LinkedList;

public class Cache<T> {

    private final LinkedList<T> items;
    private final int msize;


    public Cache(int msize) {
        if (msize <= 0) {
            throw new IllegalArgumentException("Размер кэша должен быть больше нуля");
        }

        this.msize = msize;
        this.items = new LinkedList<>();
    }

    public void add(T item) {
        items.addLast(item);
        if (items.size() > msize) {
            items.removeFirst();
        }
    }


    public boolean remove(T item) {
        return items.remove(item);
    }


    public boolean exists(T item) {
        return items.contains(item);
    }



    public T getFirst() {
        if (items.isEmpty()) {
            return null;
        }
        return items.getFirst();
    }


    public T getLast() {
        if (items.isEmpty()) {
            return null;
        }
        return items.getLast();
    }



    public T getItemByIndex(int index) {
        if (index < 0 || index >= items.size()) {
            return null;
        }
        return items.get(index);
    }

    @Override
    public String toString() {
        return items.toString();
    }


}