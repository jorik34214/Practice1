import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.*;
import java.util.List;

// ============== БАЗОВІ КЛАСИ ==============

// TODO 4: Зробіть клас LibraryItem абстрактним
// Додайте слово "abstract" перед "class"
// Реалізуйте три інтерфейси: Searchable, Rentable, Displayable
// Приклад: abstract class LibraryItem implements Searchable, Rentable, Displayable

abstract class LibraryItem implements Searchable, Rentable, Displayable {
    protected String id;
    protected String title;
    protected int year;
    protected boolean available;
    protected String rentedBy;
    protected LocalDate rentDate;

    public LibraryItem(String id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.available = true;
    }

    // TODO 5: Реалізуйте метод rent() з інтерфейсу Rentable
    // Алгоритм:
    // 1. Перевірити, чи available == true (якщо false, повернути false)
    // 2. Встановити available = false
    // 3. Зберегти userName в поле rentedBy
    // 4. Зберегти поточну дату в rentDate (використайте LocalDate.now())
    // 5. Повернути true

    @Override
    public boolean rent(String userName) {
        if (!available) return false;
        available = false;
        rentedBy = userName;
        rentDate = LocalDate.now();
        return true;
    }

    // TODO 6: Реалізуйте метод returnItem() з інтерфейсу Rentable
    // Алгоритм:
    // 1. Перевірити, чи available == false (якщо true, повернути false - нічого повертати)
    // 2. Встановити available = true
    // 3. Очистити rentedBy (встановити null)
    // 4. Очистити rentDate (встановити null)
    // 5. Повернути true

    @Override
    public boolean returnItem() {
        if (available) return false;
        available = true;
        rentedBy = null;
        rentDate = null;
        return true;
    }

    // TODO 7: Реалізуйте метод isAvailable() з інтерфейсу Rentable
    // Просто поверніть значення поля available

    @Override
    public boolean isAvailable() {
        return available;
    }

    // TODO 8: Реалізуйте метод matches() з інтерфейсу Searchable
    // Алгоритм:
    // 1. Перетворити query в нижній регістр: String lowerQuery = query.toLowerCase()
    // 2. Перевірити, чи містить id (в нижньому регістрі) підрядок lowerQuery
    // 3. АБО перевірити, чи містить title (в нижньому регістрі) підрядок lowerQuery
    // 4. Повернути результат перевірки
    // Підказка: використайте метод .toLowerCase() та .contains()

    @Override
    public boolean matches(String query) {
        String lowerQuery = query.toLowerCase();
        return id.toLowerCase().contains(lowerQuery) || title.toLowerCase().contains(lowerQuery);
    }

    // TODO 9: Створіть абстрактний метод getType()
    // Цей метод повинен повертати String (тип елемента: "Книга", "Журнал", "DVD")
    // Синтаксис: public abstract String getType();
    public abstract String getType();

    // Getters (не змінюйте)
    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getYear() { return year; }
    public String getRentedBy() { return rentedBy; }
}

