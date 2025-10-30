// ============== GENERIC-КЛАСИ ==============

// TODO 13: Створіть generic-клас Repository<T extends LibraryItem>
// Цей клас буде зберігати колекцію елементів певного типу
//
// Поля:
// - private List<T> items - список елементів (ініціалізуйте в конструкторі як new ArrayList<>())
//
// Методи, які потрібно реалізувати:
//
// 1. public void add(T item)
//    Додає елемент до списку items
//
// 2. public boolean remove(String id)
//    Видаляє елемент за id
//    Алгоритм:
//    - Пройдіть по всіх елементах items (використайте цикл for)
//    - Якщо знайдено елемент з відповідним id, видаліть його (items.remove(i)) і поверніть true
//    - Якщо не знайдено, поверніть false
//
// 3. public T findById(String id)
//    Шукає елемент за id
//    Алгоритм:
//    - Пройдіть по всіх елементах items
//    - Якщо знайдено елемент з відповідним id, поверніть його
//    - Якщо не знайдено, поверніть null
//
// 4. public List<T> getAll()
//    Повертає копію списку всіх елементів
//    Поверніть: new ArrayList<>(items)
//
// 5. public List<T> search(String query)
//    Шукає елементи, які відповідають запиту
//    Алгоритм:
//    - Створіть новий список результатів: List<T> results = new ArrayList<>();
//    - Пройдіть по всіх елементах items
//    - Якщо item.matches(query) == true, додайте item до results
//    - Поверніть results

import java.util.ArrayList;
import java.util.List;

    class Repository<T extends LibraryItem> {
    private List<T> items;

    // Конструктор
    public Repository() {
        this.items = new ArrayList<>();
    }

    // 1. Додати елемент
    public void add(T item) {
        items.add(item);
    }

    // 2. Видалити елемент за id
    public boolean remove(String id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).id.equals(id)) {
                items.remove(i);
                return true;
            }
        }
        return false;
    }

    // 3. Знайти елемент за id
    public T findById(String id) {
        for (T item : items) {
            if (item.id.equals(id)) {
                return item;
            }
        }
        return null;
    }

    // 4. Повернути копію списку всіх елементів
    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    // 5. Пошук елементів за запитом
    public List<T> search(String query) {
        List<T> results = new ArrayList<>();
        for (T item : items) {
            if (item.matches(query)) {
                results.add(item);
            }
        }
        return results;
    }
}
