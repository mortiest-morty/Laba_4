package Point;

import java.util.Arrays;

public class MyArray<T> {
    private Object[] data;   
    private int size;        

    public MyArray() {
        this(10);            // ёмкость по умолчанию
    }

    public MyArray(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Ёмкость не может быть отрицательной");
        }
        this.data = new Object[capacity];
        this.size = 0;
    }

    // Добавить элемент в конец
    public void add(T value) {
        if (size == data.length) {
            grow();          // расширяем массив, если места нет
        }
        data[size++] = value;
    }

    // Получить элемент по индексу
    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Индекс " + index + " вне диапазона [0, " + size + ")");
        }
        return (T) data[index];   // приведение безопасно: туда клали только T
    }

    // Заменить элемент по индексу
    public void set(int index, T value) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Индекс " + index + " вне диапазона [0, " + size + ")");
        }
        data[index] = value;
    }

    // Удалить элемент по индексу (со сдвигом)
    @SuppressWarnings("unchecked")
    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Индекс " + index + " вне диапазона [0, " + size + ")");
        }
        T removed = (T) data[index];
        int moved = size - index - 1;
        if (moved > 0) {
            System.arraycopy(data, index + 1, data, index, moved);
        }
        data[--size] = null;   // чтобы GC мог освободить объект
        return removed;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Расширение внутреннего массива (обычно вдвое)
    private void grow() {
        int newCapacity = data.length == 0 ? 1 : data.length * 2;
        data = Arrays.copyOf(data, newCapacity);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) sb.append(", ");
            sb.append(data[i]);
        }
        sb.append("]");
        return sb.toString();
    }
}