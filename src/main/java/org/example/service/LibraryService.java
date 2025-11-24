package org.example.service;


import org.example.dao.AuthorDao;
import org.example.dao.BookDao;
import org.example.entity.Author;
import org.example.entity.Book;


import java.util.List;
import java.util.Optional;

public class LibraryService {
    private AuthorDao authorDao = new AuthorDao();
    private BookDao bookDao = new BookDao();


    public Author createAuthor(String name) {
        Author a = new Author(
                name
        );
        return authorDao.save(
                a
        );
    }

    public Book createBook(String title, int year, Author author) {
        Book b = new Book(
                title,
                year
        );
        author.addBook(b);

        // Save author will cascade and save book
        authorDao.save(
                author
        );
        return b;
    }

    public List<Author> listAuthors() {
        return authorDao.findAll();
    }

    // Example Criteria API: books published after year X
//    public List<Book> findBooksPublishedAfter(int year) {
//        SessionFactory sf = HibernateUtil.getSessionFactory();
//        try (Session session = sf.openSession()) {
//            CriteriaBuilder cb = session.getCriteriaBuilder();
//            jakarta.persistence.criteria.CriteriaQuery<Book> cq = cb.createQuery(Book.class);
//            jakarta.persistence.criteria.Root<Book> root = cq.from(Book.class);
//            cq.select(root).where(cb.gt(root.get("yearPublished"), year));
//            return session.createQuery(cq).getResultList();
//        }
//    }

    public Optional<Author> findAuthorById(Long id) {
        return authorDao.findById(id);
    }

    public Optional<Book> findBookById(Long id) {
        return bookDao.findById(id);
    }

    public void deleteBook(Book book) {
        bookDao.delete(book);
    }

    public void deleteAuthor(Author author) {
        authorDao.delete(author);
    }
}
