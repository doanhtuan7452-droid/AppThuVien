package com.example.thuvien.strategies;

import com.example.thuvien.models.BookDisplay;

import java.util.List;

public interface BookSearchStrategy {
    List<BookDisplay> filter(List<BookDisplay> source, String query);
}
