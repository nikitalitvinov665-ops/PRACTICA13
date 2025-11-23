class Book implements Comparable<Book> {
    private String title;
    private String author;
    private int year;
    private double price;

    public Book(String title, String author, int year, double price) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.price = price;
    }

    // Собственная реализация сравнения:
    // Сначала сравниваем по автору, затем по названию, затем по году
    @Override
    public int compareTo(Book other) {
        // Сравнение по автору
        int authorCompare = this.author.compareTo(other.author);
        if (authorCompare != 0) {
            return authorCompare;
        }

        // Если авторы одинаковые, сравниваем по названию
        int titleCompare = this.title.compareTo(other.title);
        if (titleCompare != 0) {
            return titleCompare;
        }

        // Если названия одинаковые, сравниваем по году издания
        return Integer.compare(this.year, other.year);
    }

    @Override
    public String toString() {
        return String.format("Book{author='%s', title='%s', year=%d, price=%.2f}",
                author, title, year, price);
    }

    public static void main(String[] args) {
        Book[] books = {
                new Book("Преступление и наказание", "Достоевский Ф.М.", 1866, 450.0),
                new Book("Война и мир", "Толстой Л.Н.", 1869, 1200.0),
                new Book("Анна Каренина", "Толстой Л.Н.", 1877, 800.0),
                new Book("Идиот", "Достоевский Ф.М.", 1869, 500.0),
                new Book("Отцы и дети", "Тургенев И.С.", 1862, 400.0)
        };

        // Сортировка с использованием нашей реализации Comparable
        java.util.Arrays.sort(books);

        System.out.println("Книги отсортированы по автору, названию и году:");
        for (Book book : books) {
            System.out.println(book);
        }
    }
}