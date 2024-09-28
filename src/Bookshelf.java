import java.util.ArrayList;

public class Bookshelf {
    private final int id;
    private final ArrayList<Book> books;

    public Bookshelf(int id) {
        this.id = id;
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public Bookshelf cloneBookshelf(int id) {
        Bookshelf bookshelf = new Bookshelf(id);
        for (Book book : books) {
            bookshelf.addBook(book.clone());
        }
        return bookshelf;
    }

    public void filter(int num) {
        books.removeIf(book -> book.getScore() < num);
    }

    public void join(Bookshelf bookShelf) {
        for (Book book : bookShelf.books) {
            if (!books.contains(book)) {
                books.add(book);
            }
        }
    }

    public void addMagic(String magic) {
        for (Book book : books) {
            book.addMagic(magic);
        }
    }

    public void subMagic(int a, int b) {
        for (Book book : books) {
            book.subMagic(a, b);
        }
    }

    public int getNum1() {
        return books.size();
    }

    public int getNum2(String s) {
        int res = 0;
        for (Book book : books) {
            if (book.contains(s)) {
                res++;
            }
        }
        return res;
    }
}
