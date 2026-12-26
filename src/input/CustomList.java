package input;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

/**
 * Собственная реализация динамической коллекции (дополнительное задание 3*).
 */
public class CustomList<T> implements List<T> {

    private static final int DEFAULT_CAPACITY = 10;

    private Object[] data;
    private int size;

    public CustomList() {
        this.data = new Object[DEFAULT_CAPACITY];
    }

    public CustomList(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException(
                    "Емкость не может быть отрицательной."
            );
        }

        this.data = new Object[Math.max(initialCapacity, DEFAULT_CAPACITY)];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {

            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < size;
            }

            @Override
            @SuppressWarnings("unchecked")
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }

                return (T) data[index++];
            }
        };
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        System.arraycopy(data, 0, result, 0, size);
        return result;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <E> E[] toArray(E[] array) {
        if (array.length < size) {
            return (E[]) java.util.Arrays.copyOf(
                    data,
                    size,
                    array.getClass()
            );
        }

        System.arraycopy(data, 0, array, 0, size);

        if (array.length > size) {
            array[size] = null;
        }

        return array;
    }

    @Override
    public boolean add(T element) {
        ensureCapacity(size + 1);
        data[size++] = element;
        return true;
    }

    @Override
    public boolean remove(Object o) {
        int index = indexOf(o);

        if (index < 0) {
            return false;
        }

        remove(index);
        return true;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        Objects.requireNonNull(c);

        for (Object element : c) {
            if (!contains(element)) {
                return false;
            }
        }

        return true;
    }

    @Override
    public boolean addAll(Collection<? extends T> c) {
        Objects.requireNonNull(c);

        // Создаем копию, чтобы корректно обработать addAll(this).
        List<T> elements = new java.util.ArrayList<>(c);

        if (elements.isEmpty()) {
            return false;
        }

        ensureCapacity(size + elements.size());

        for (T element : elements) {
            data[size++] = element;
        }

        return true;
    }

    @Override
    public boolean addAll(int index, Collection<? extends T> c) {
        checkIndexForAdd(index);
        Objects.requireNonNull(c);

        // Создаем копию, чтобы корректно обработать добавление самой себя.
        List<T> elements = new java.util.ArrayList<>(c);

        if (elements.isEmpty()) {
            return false;
        }

        ensureCapacity(size + elements.size());

        System.arraycopy(
                data,
                index,
                data,
                index + elements.size(),
                size - index
        );

        for (int i = 0; i < elements.size(); i++) {
            data[index + i] = elements.get(i);
        }

        size += elements.size();

        return true;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        Objects.requireNonNull(c);

        boolean changed = false;

        for (int i = size - 1; i >= 0; i--) {
            if (c.contains(data[i])) {
                remove(i);
                changed = true;
            }
        }

        return changed;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        Objects.requireNonNull(c);

        boolean changed = false;

        for (int i = size - 1; i >= 0; i--) {
            if (!c.contains(data[i])) {
                remove(i);
                changed = true;
            }
        }

        return changed;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }

        size = 0;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) data[index];
    }

    @Override
    @SuppressWarnings("unchecked")
    public T set(int index, T element) {
        checkIndex(index);

        T old = (T) data[index];
        data[index] = element;

        return old;
    }

    @Override
    public void add(int index, T element) {
        checkIndexForAdd(index);
        ensureCapacity(size + 1);

        System.arraycopy(
                data,
                index,
                data,
                index + 1,
                size - index
        );

        data[index] = element;
        size++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T remove(int index) {
        checkIndex(index);

        T old = (T) data[index];

        int moved = size - index - 1;

        if (moved > 0) {
            System.arraycopy(
                    data,
                    index + 1,
                    data,
                    index,
                    moved
            );
        }

        data[--size] = null;

        return old;
    }

    @Override
    public int indexOf(Object o) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(data[i], o)) {
                return i;
            }
        }

        return -1;
    }

    @Override
    public int lastIndexOf(Object o) {
        for (int i = size - 1; i >= 0; i--) {
            if (Objects.equals(data[i], o)) {
                return i;
            }
        }

        return -1;
    }

    @Override
    public ListIterator<T> listIterator() {
        return listIterator(0);
    }

    @Override
    public ListIterator<T> listIterator(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException(
                    "Индекс: " + index
            );
        }

        return new ListIterator<>() {

            private int cursor = index;
            private int lastReturned = -1;

            @Override
            public boolean hasNext() {
                return cursor < size;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }

                lastReturned = cursor;
                return get(cursor++);
            }

            @Override
            public boolean hasPrevious() {
                return cursor > 0;
            }

            @Override
            public T previous() {
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }

                lastReturned = --cursor;
                return get(cursor);
            }

            @Override
            public int nextIndex() {
                return cursor;
            }

            @Override
            public int previousIndex() {
                return cursor - 1;
            }

            @Override
            public void remove() {
                if (lastReturned < 0) {
                    throw new IllegalStateException();
                }

                CustomList.this.remove(lastReturned);

                if (lastReturned < cursor) {
                    cursor--;
                }

                lastReturned = -1;
            }

            @Override
            public void set(T e) {
                if (lastReturned < 0) {
                    throw new IllegalStateException();
                }

                CustomList.this.set(lastReturned, e);
            }

            @Override
            public void add(T e) {
                CustomList.this.add(cursor++, e);
                lastReturned = -1;
            }
        };
    }

    /**
     * Возвращает представление указанной части исходного списка.
     * Изменения элементов через подсписок отражаются в исходном списке.
     */
    @Override
    public List<T> subList(int fromIndex, int toIndex) {
        if (fromIndex < 0 || toIndex > size || fromIndex > toIndex) {
            throw new IndexOutOfBoundsException(
                    "Диапазон: [" + fromIndex + ", " + toIndex + "]"
            );
        }

        return new AbstractList<>() {

            private final int offset = fromIndex;
            private int length = toIndex - fromIndex;

            @Override
            public T get(int index) {
                checkSubListIndex(index);
                return CustomList.this.get(offset + index);
            }

            @Override
            public int size() {
                return length;
            }

            @Override
            public T set(int index, T element) {
                checkSubListIndex(index);
                return CustomList.this.set(offset + index, element);
            }

            @Override
            public void add(int index, T element) {
                checkSubListIndexForAdd(index);

                CustomList.this.add(offset + index, element);
                length++;
            }

            @Override
            public T remove(int index) {
                checkSubListIndex(index);

                T removed = CustomList.this.remove(offset + index);
                length--;

                return removed;
            }

            private void checkSubListIndex(int index) {
                if (index < 0 || index >= length) {
                    throw new IndexOutOfBoundsException(
                            "Индекс: " + index + ", размер: " + length
                    );
                }
            }

            private void checkSubListIndexForAdd(int index) {
                if (index < 0 || index > length) {
                    throw new IndexOutOfBoundsException(
                            "Индекс: " + index + ", размер: " + length
                    );
                }
            }
        };
    }

    // --- Методы List, появившиеся в Java 8+ ---

    @Override
    public boolean removeIf(Predicate<? super T> filter) {
        Objects.requireNonNull(filter);

        boolean changed = false;

        for (int i = size - 1; i >= 0; i--) {
            if (filter.test(get(i))) {
                remove(i);
                changed = true;
            }
        }

        return changed;
    }

    @Override
    public void replaceAll(UnaryOperator<T> operator) {
        Objects.requireNonNull(operator);

        for (int i = 0; i < size; i++) {
            data[i] = operator.apply(get(i));
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public void sort(Comparator<? super T> c) {
        Comparator<? super T> comparator = c;

        if (comparator == null) {
            comparator = (first, second) ->
                    ((Comparable<Object>) first).compareTo(second);
        }

        // Собственная сортировка вставками.
        for (int i = 1; i < size; i++) {
            T key = get(i);
            int j = i - 1;

            while (j >= 0 && comparator.compare(get(j), key) > 0) {
                data[j + 1] = data[j];
                j--;
            }

            data[j + 1] = key;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof List<?> other)) {
            return false;
        }

        if (size != other.size()) {
            return false;
        }

        Iterator<T> it1 = iterator();
        Iterator<?> it2 = other.iterator();

        while (it1.hasNext() && it2.hasNext()) {
            if (!Objects.equals(it1.next(), it2.next())) {
                return false;
            }
        }

        return true;
    }

    @Override
    public int hashCode() {
        int result = 1;

        for (int i = 0; i < size; i++) {
            result = 31 * result
                    + (data[i] == null ? 0 : data[i].hashCode());
        }

        return result;
    }

    // --- Внутренние методы ---

    private void ensureCapacity(int required) {
        if (required > data.length) {
            int newCapacity = Math.max(required, data.length * 2);

            Object[] newData = new Object[newCapacity];

            System.arraycopy(
                    data,
                    0,
                    newData,
                    0,
                    size
            );

            data = newData;
        }
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Индекс: " + index + ", размер: " + size
            );
        }
    }

    private void checkIndexForAdd(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException(
                    "Индекс: " + index + ", размер: " + size
            );
        }
    }
}