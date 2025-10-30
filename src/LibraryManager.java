// TODO 14: Створіть клас LibraryManager
// Цей клас управляє всіма репозиторіями
//
// Поля:
// - private Repository<Book> bookRepository
// - private Repository<Magazine> magazineRepository
// - private Repository<DVD> dvdRepository
//
// Методи, які потрібно реалізувати:
//
// 1. Конструктор LibraryManager()
//    Ініціалізуйте всі три репозиторії (створіть нові об'єкти Repository)
//
// 2. public void addItem(LibraryItem item)
//    Додає елемент до відповідного репозиторію (використовує поліморфізм)
//    Алгоритм:
//    - Якщо item instanceof Book, додайте до bookRepository (приведіть тип: (Book)item)
//    - Інакше якщо item instanceof Magazine, додайте до magazineRepository
//    - Інакше якщо item instanceof DVD, додайте до dvdRepository
//
// 3. public List<LibraryItem> getAllItems()
//    Повертає всі елементи з усіх репозиторіїв
//    Алгоритм:
//    - Створіть новий список: List<LibraryItem> allItems = new ArrayList<>();
//    - Додайте всі елементи з bookRepository.getAll() в allItems (використайте addAll)
//    - Додайте всі елементи з magazineRepository.getAll() в allItems
//    - Додайте всі елементи з dvdRepository.getAll() в allItems
//    - Поверніть allItems
//
// 4. public List<LibraryItem> searchAll(String query)
//    Шукає елементи у всіх репозиторіях
//    Алгоритм аналогічний getAllItems(), але використовуйте search(query) замість getAll()
//
// 5. public LibraryItem findById(String id)
//    Шукає елемент за id у всіх репозиторіях
//    Алгоритм:
//    - Спробуйте знайти в bookRepository.findById(id), якщо не null - поверніть
//    - Спробуйте знайти в magazineRepository.findById(id), якщо не null - поверніть
//    - Спробуйте знайти в dvdRepository.findById(id), якщо не null - поверніть
//    - Якщо нічого не знайдено, поверніть null

import java.util.ArrayList;
import java.util.List;

public class LibraryManager {
    private Repository<Book> bookRepository;
    private Repository<Magazine> magazineRepository;
    private Repository<DVD> dvdRepository;

    // 1. Конструктор
    public LibraryManager() {
        bookRepository = new Repository<>();
        magazineRepository = new Repository<>();
        dvdRepository = new Repository<>();
    }

    // 2. Додати елемент у відповідний репозиторій
    public void addItem(LibraryItem item) {
        if (item instanceof Book) {
            bookRepository.add((Book) item);
        } else if (item instanceof Magazine) {
            magazineRepository.add((Magazine) item);
        } else if (item instanceof DVD) {
            dvdRepository.add((DVD) item);
        }
    }

    // 3. Повернути всі елементи з усіх репозиторіїв
    public List<LibraryItem> getAllItems() {
        List<LibraryItem> allItems = new ArrayList<>();
        allItems.addAll(bookRepository.getAll());
        allItems.addAll(magazineRepository.getAll());
        allItems.addAll(dvdRepository.getAll());
        return allItems;
    }

    // 4. Пошук елементів у всіх репозиторіях
    public List<LibraryItem> searchAll(String query) {
        List<LibraryItem> results = new ArrayList<>();
        results.addAll(bookRepository.search(query));
        results.addAll(magazineRepository.search(query));
        results.addAll(dvdRepository.search(query));
        return results;
    }

    // 5. Знайти елемент за id у всіх репозиторіях
    public LibraryItem findById(String id) {
        LibraryItem item = bookRepository.findById(id);
        if (item != null) return item;

        item = magazineRepository.findById(id);
        if (item != null) return item;

        item = dvdRepository.findById(id);
        return item;
    }
}
