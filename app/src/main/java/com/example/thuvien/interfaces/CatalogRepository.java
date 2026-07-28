package com.example.thuvien.interfaces;

import com.example.thuvien.models.ActivityLog;
import com.example.thuvien.models.Author;
import com.example.thuvien.models.Book;
import com.example.thuvien.models.BookDetail;
import com.example.thuvien.models.BookDisplay;
import com.example.thuvien.models.Title;

import java.util.List;

public interface CatalogRepository {
    boolean addBook(Book book);

    boolean updateBook(Book book);

    boolean markBookAsLost(String maSach);

    List<Book> getAllBooks();

    boolean addAuthor(Author author);

    boolean updateAuthor(Author author);

    boolean deleteAuthor(String maTacGia);

    List<Author> getAllAuthors();

    boolean addTitle(Title title);

    boolean updateTitle(Title title);

    boolean deleteTitle(String maTua);

    List<Title> getAllTitles();

    List<BookDisplay> getAllBookDisplays();

    BookDetail getBookDetail(String maSach);

    boolean updateTitleAuthors(String maTua, List<String> listMaTacGia);

    boolean ensureTitleAuthorLinks(String maTua, List<String> listMaTacGia);

    boolean updateBookAuthors(String maSach, List<String> listMaTacGia);

    List<String> getAuthorsByBook(String maSach);

    List<ActivityLog> getAllActivityLogs();
}
