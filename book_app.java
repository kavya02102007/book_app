public class book_app {
    public static void main(String[] args) {

        // Create three fictional Book objects and store them in an array
        Book[] books = {
            new Book("The Hidden Garden", "Ananya Rao", 240),
            new Book("Beyond the Stars", "Arjun Mehta", 350),
            new Book("The Last Adventure", "Mira Das", 420)
        };

        int totalPages = 0;
        int booksOver300Pages = 0;

        // Print each book summary and calculate the required values
        System.out.println("Book Details:");

        for (Book book : books) {
            System.out.println(book.summary());

            totalPages += book.getPages();

            if (book.getPages() > 300) {
                booksOver300Pages++;
            }
        }

        // Print the results
        System.out.println();
        System.out.println("Total number of pages: " + totalPages);
        System.out.println("Number of books with more than 300 pages: " + booksOver300Pages);
    }
}
