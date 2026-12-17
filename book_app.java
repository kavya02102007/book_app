public class book_app {
    public static void main(String[] args) {
        Book[] books = {
            new Book("The Silver Lantern", "Asha Verma", 240),
            new Book("Clouds Over Meadowfield", "Rohan Das", 352),
            new Book("The Clockwork Garden", "Meera Iyer", 415)
        };

        int totalPages = 0;
        int longBooks = 0;

        for (Book book : books) {
            System.out.println(book.summary());
            totalPages += book.getPages();
            if (book.getPages() > 300) {
                longBooks++;
            }
        }

        System.out.println("Total pages: " + totalPages);
        System.out.println("Books with more than 300 pages: " + longBooks);
    }
}
