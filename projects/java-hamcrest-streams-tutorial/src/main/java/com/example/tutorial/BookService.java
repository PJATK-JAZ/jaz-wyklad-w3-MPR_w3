package com.example.tutorial;

import java.util.*;

public interface BookService {
  List<String> titlesByAuthorAndYear(Collection<Book> books, String authorFragment, int yearExclusive);
  double averagePriceByTag(Collection<Book> books, String tag);
  java.util.Map<Integer, java.util.List<String>> titlesGroupedByYear(Collection<Book> books);
  java.util.Map<String, Book> mostExpensiveByTag(Collection<Book> books);
  List<String> qualifiedAuthors(Collection<Book> books);
}
