import input.CustomList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

import static org.junit.jupiter.api.Assertions.*;

class CustomListTest {

    private CustomList<Integer> list;

    @BeforeEach
    void setUp() {
        list = new CustomList<>();
    }

    @Test
    @DisplayName("Добавление элементов и получение размера коллекции")
    void shouldAddElementsAndReturnCorrectSize() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(3, list.size());
        assertFalse(list.isEmpty());
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    @DisplayName("Получение и изменение элемента по индексу")
    void shouldGetAndSetElement() {
        list.add(10);
        list.add(20);

        Integer oldValue = list.set(1, 50);

        assertEquals(20, oldValue);
        assertEquals(50, list.get(1));
    }

    @Test
    @DisplayName("Добавление элемента по индексу")
    void shouldAddElementAtIndex() {
        list.add(10);
        list.add(30);

        list.add(1, 20);

        assertEquals(List.of(10, 20, 30), list);
    }

    @Test
    @DisplayName("Удаление элемента по индексу")
    void shouldRemoveElementAtIndex() {
        list.addAll(List.of(10, 20, 30));

        Integer removed = list.remove(1);

        assertEquals(20, removed);
        assertEquals(List.of(10, 30), list);
    }

    @Test
    @DisplayName("Поиск элементов в коллекции")
    void shouldFindElements() {
        list.addAll(List.of(10, 20, 30, 20));

        assertTrue(list.contains(20));
        assertFalse(list.contains(40));
        assertEquals(1, list.indexOf(20));
        assertEquals(3, list.lastIndexOf(20));
    }

    @Test
    @DisplayName("Добавление другой коллекции")
    void shouldAddAllElementsFromCollection() {
        list.add(10);

        list.addAll(List.of(20, 30));

        assertEquals(List.of(10, 20, 30), list);
    }

    @Test
    @DisplayName("Добавление коллекции по индексу")
    void shouldAddAllElementsAtIndex() {
        list.addAll(List.of(10, 40));

        list.addAll(1, List.of(20, 30));

        assertEquals(List.of(10, 20, 30, 40), list);
    }

    @Test
    @DisplayName("Безопасное добавление коллекции в саму себя")
    void shouldAddCollectionToItself() {
        list.addAll(List.of(10, 20));

        list.addAll(list);

        assertEquals(List.of(10, 20, 10, 20), list);
    }

    @Test
    @DisplayName("Удаление всех элементов указанной коллекции")
    void shouldRemoveAllElementsFromCollection() {
        list.addAll(List.of(10, 20, 30, 40));

        list.removeAll(List.of(20, 40));

        assertEquals(List.of(10, 30), list);
    }

    @Test
    @DisplayName("Сохранение только элементов указанной коллекции")
    void shouldRetainAllElementsFromCollection() {
        list.addAll(List.of(10, 20, 30, 40));

        list.retainAll(List.of(20, 40, 50));

        assertEquals(List.of(20, 40), list);
    }

    @Test
    @DisplayName("Очистка коллекции")
    void shouldClearCollection() {
        list.addAll(List.of(10, 20, 30));

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    @DisplayName("Удаление элементов по условию")
    void shouldRemoveElementsByPredicate() {
        list.addAll(List.of(1, 2, 3, 4, 5));

        boolean changed = list.removeIf(number -> number % 2 == 0);

        assertTrue(changed);
        assertEquals(List.of(1, 3, 5), list);
    }

    @Test
    @DisplayName("Замена элементов по оператору")
    void shouldReplaceAllElements() {
        list.addAll(List.of(1, 2, 3));

        list.replaceAll(number -> number * 2);

        assertEquals(List.of(2, 4, 6), list);
    }

    @Test
    @DisplayName("Сортировка коллекции в естественном порядке")
    void shouldSortElementsNaturally() {
        list.addAll(List.of(5, 2, 4, 1, 3));

        list.sort(null);

        assertEquals(List.of(1, 2, 3, 4, 5), list);
    }

    @Test
    @DisplayName("Преобразование коллекции в массив")
    void shouldConvertCollectionToArray() {
        list.addAll(List.of(10, 20, 30));

        Object[] result = list.toArray();

        assertArrayEquals(new Object[]{10, 20, 30}, result);
    }

    @Test
    @DisplayName("Преобразование коллекции в типизированный массив")
    void shouldConvertCollectionToTypedArray() {
        list.addAll(List.of(10, 20, 30));

        Integer[] result = list.toArray(new Integer[0]);

        assertArrayEquals(new Integer[]{10, 20, 30}, result);
    }

    @Test
    @DisplayName("Работа итератора")
    void shouldIterateOverElements() {
        list.addAll(List.of(10, 20, 30));

        List<Integer> result = new ArrayList<>();

        for (Integer number : list) {
            result.add(number);
        }

        assertEquals(List.of(10, 20, 30), result);
    }

    @Test
    @DisplayName("Работа ListIterator")
    void shouldUseListIterator() {
        list.addAll(List.of(10, 20, 30));

        ListIterator<Integer> iterator = list.listIterator();

        assertEquals(10, iterator.next());
        assertEquals(20, iterator.next());

        iterator.set(25);
        iterator.add(27);

        assertEquals(List.of(10, 25, 27, 30), list);
    }

    @Test
    @DisplayName("Создание подсписка")
    void shouldCreateSubList() {
        list.addAll(List.of(10, 20, 30, 40));

        List<Integer> subList = list.subList(1, 3);

        assertEquals(List.of(20, 30), subList);
    }

    @Test
    @DisplayName("Изменение подсписка отражается в исходной коллекции")
    void shouldReflectSubListChangesInOriginalList() {
        list.addAll(List.of(10, 20, 30, 40));

        List<Integer> subList = list.subList(1, 3);
        subList.set(0, 25);

        assertEquals(List.of(10, 25, 30, 40), list);
    }

    @Test
    @DisplayName("Сравнение коллекций и вычисление хеш-кода")
    void shouldCompareCollections() {
        list.addAll(List.of(10, 20, 30));

        List<Integer> anotherList = new ArrayList<>(List.of(10, 20, 30));

        assertEquals(anotherList, list);
        assertEquals(anotherList.hashCode(), list.hashCode());
    }

    @Test
    @DisplayName("Проверка обработки некорректных индексов")
    void shouldThrowExceptionForInvalidIndexes() {
        list.add(10);

        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(2, 20));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(1));
    }
}