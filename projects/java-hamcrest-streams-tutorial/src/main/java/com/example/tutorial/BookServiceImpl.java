package com.example.tutorial;

import java.util.*;
import java.util.stream.*;

public class BookServiceImpl implements BookService {
  @Override
  public List<String> titlesByAuthorAndYear(Collection<Book> books, String authorFragment, int yearExclusive) {
    String frag = Optional.ofNullable(authorFragment).orElse("").toLowerCase();
    return books.stream()
      .filter(b -> b.author().toLowerCase().contains(frag))
      .filter(b -> b.year() > yearExclusive)
      .map(Book::title)
      .sorted()
      .toList();
  }

  @Override
  public double averagePriceByTag(Collection<Book> books, String tag) {
    String t = Optional.ofNullable(tag).orElse("");
    return books.stream()
      .filter(b -> b.tags().contains(t))
      .mapToDouble(Book::price)
      .average()
      .orElse(0.0);
  }

  @Override
  public Map<Integer, List<String>> titlesGroupedByYear(Collection<Book> books) {
    return books.stream()
      .collect(Collectors.groupingBy(
        Book::year,
        Collectors.mapping(Book::title, Collectors.toList())
      ));
  }

  @Override
  public Map<String, Book> mostExpensiveByTag(Collection<Book> books) {
    return books.stream()
      .flatMap(b -> b.tags().stream().map(t -> Map.entry(t, b)))
      .collect(Collectors.groupingBy(
        Map.Entry::getKey,
        Collectors.collectingAndThen(
          Collectors.maxBy(Comparator.comparingDouble(e -> e.getValue().price())),
          opt -> opt.orElseThrow().getValue()
        )
      ));
  }

  @Override
  public List<String> qualifiedAuthors(Collection<Book> books) {
    return books.stream()
      .filter(b -> b.year() > 2010)
      .filter(b -> b.tags().contains("architecture") || b.tags().contains("ddd"))
      .map(Book::author)
      .distinct()
      .sorted()
      .toList();
  }
}
