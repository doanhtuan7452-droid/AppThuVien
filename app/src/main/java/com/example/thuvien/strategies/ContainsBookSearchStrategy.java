package com.example.thuvien.strategies;

import com.example.thuvien.models.BookDisplay;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ContainsBookSearchStrategy implements BookSearchStrategy {

    private final BookMatchHandler matchHandler;

    // DESIGN PATTERN: Strategy
    // Purpose: Encapsulate the book filtering algorithm so UI can swap search logic easily.
    // Used in: DanhSachSachFragment
    // Benefit: New search behaviors can be added without modifying fragment logic.
    //
    // DESIGN PATTERN: Chain of Responsibility
    // Purpose: Evaluate query matching across multiple book fields through a handler chain.
    // Used in: BookMatchHandler chain (id -> author -> title)
    // Benefit: Matching rules stay small, isolated, and easy to reorder/extend.
    public ContainsBookSearchStrategy() {
        BookMatchHandler idHandler = new BookIdMatchHandler();
        BookMatchHandler authorHandler = new BookAuthorMatchHandler();
        BookMatchHandler titleHandler = new BookTitleMatchHandler();
        idHandler.setNext(authorHandler);
        authorHandler.setNext(titleHandler);
        this.matchHandler = idHandler;
    }

    @Override
    public List<BookDisplay> filter(List<BookDisplay> source, String query) {
        List<BookDisplay> filtered = new ArrayList<>();
        if (source == null) {
            return filtered;
        }

        String normalizedQuery = normalize(query);
        if (normalizedQuery.isEmpty()) {
            filtered.addAll(source);
            return filtered;
        }

        for (BookDisplay book : source) {
            if (matchHandler.matches(book, normalizedQuery)) {
                filtered.add(book);
            }
        }
        return filtered;
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }

    private abstract static class BookMatchHandler {
        private BookMatchHandler next;

        void setNext(BookMatchHandler next) {
            this.next = next;
        }

        boolean matches(BookDisplay book, String query) {
            if (match(book, query)) {
                return true;
            }
            return next != null && next.matches(book, query);
        }

        abstract boolean match(BookDisplay book, String query);

        String safeLower(String value) {
            return value == null ? "" : value.toLowerCase(Locale.ROOT);
        }
    }

    private static class BookIdMatchHandler extends BookMatchHandler {
        @Override
        boolean match(BookDisplay book, String query) {
            return book != null && safeLower(book.getMaSach()).contains(query);
        }
    }

    private static class BookAuthorMatchHandler extends BookMatchHandler {
        @Override
        boolean match(BookDisplay book, String query) {
            return book != null && safeLower(book.getTacGia()).contains(query);
        }
    }

    private static class BookTitleMatchHandler extends BookMatchHandler {
        @Override
        boolean match(BookDisplay book, String query) {
            return book != null && safeLower(book.getTuaSach()).contains(query);
        }
    }
}
