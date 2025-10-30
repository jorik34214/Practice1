// TODO 2: Створіть інтерфейс Rentable
// Цей інтерфейс описує можливість орендувати елемент
// Повинен містити три методи:
// - boolean rent(String userName) - орендує елемент для користувача, повертає true якщо успішно
// - boolean returnItem() - повертає елемент з оренди, повертає true якщо успішно
// - boolean isAvailable() - повертає true, якщо елемент доступний для оренди

interface Rentable {
    boolean rent(String userName);
    boolean returnItem();
    boolean isAvailable();
}