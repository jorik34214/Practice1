// TODO 11: Створіть клас Magazine, який успадковує LibraryItem
// Додаткові поля:
// - private int issueNumber (номер випуску)
// - private String publisher (видавець)
//
// Що потрібно реалізувати (аналогічно Book):
// 1. Конструктор: public Magazine(String id, String title, int year, int issueNumber, String publisher)
// 2. Метод getType() - поверніть "Журнал"
// 3. Метод toTableRow() - в полі [4] поверніть "Випуск: " + issueNumber + ", Видавець: " + publisher
//    В полі [5] використайте "Доступний" : "Орендований"
// 4. Перевизначте matches() - додайте перевірку publisher
// 5. Додайте getters: getIssueNumber() та getPublisher()

public class Magazine extends LibraryItem {
    private int issueNumber;
    private String publisher;

    // 1. Конструктор
    public Magazine(String id, String title, int year, int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    // 2. Метод getType()
    @Override
    public String getType() {
        return "Журнал";
    }

    // 3. Метод toTableRow()
    @Override
    public String[] toTableRow() {
        return new String[] {
                id,
                getType(),
                title,
                String.valueOf(year),
                "Випуск: " + issueNumber + ", Видавець: " + publisher,
                available ? "Доступний" : "Орендований",
                rentedBy != null ? rentedBy : "-"
        };
    }

    // 4. Перевизначений метод matches()
    @Override
    public boolean matches(String query) {
        String lowerQuery = query.toLowerCase();
        return super.matches(query) || publisher.toLowerCase().contains(lowerQuery);
    }

    // 5. Getters
    public int getIssueNumber() {
        return issueNumber;
    }

    public String getPublisher() {
        return publisher;
    }
}

