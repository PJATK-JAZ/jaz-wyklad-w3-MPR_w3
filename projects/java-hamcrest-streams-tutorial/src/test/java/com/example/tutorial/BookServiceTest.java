package com.example.tutorial;

import org.junit.jupiter.api.*;
import java.util.List;
import java.util.Map;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

class BookServiceTest {

  private BookService svc;
  private List<Book> books;

  @BeforeEach
  void setUp() {
    svc = new BookServiceImpl();
    books = List.of(
      new Book("Effective Java", "Joshua Bloch", 2018, List.of("java","best-practices"), 199.90),
      new Book("Java Concurrency in Practice", "Brian Goetz", 2006, List.of("java","concurrency"), 169.00),
      new Book("Clean Code", "Robert C. Martin", 2008, List.of("craft"), 149.99),
      new Book("Refactoring", "Martin Fowler", 2018, List.of("refactoring","craft"), 219.00),
      new Book("Domain-Driven Design", "Eric Evans", 2003, List.of("ddd","architecture"), 239.00)
    );
  }

  @Test
  void titlesByAuthorAndYear_ok() {
    var res = svc.titlesByAuthorAndYear(books, "Martin", 2005);
    assertThat(res, contains("Clean Code", "Refactoring"));
  }

  @Test
  void averagePriceByTag_ok() {
    double avg = svc.averagePriceByTag(books, "java");
    assertThat(avg, closeTo(184.45, 0.01));
  }

  @Test
  void titlesGroupedByYear_ok() {
    Map<Integer, List<String>> map = svc.titlesGroupedByYear(books);
    assertThat(map.get(2018), containsInAnyOrder("Effective Java", "Refactoring"));
  }

  @Test
  void mostExpensiveByTag_ok() {
    Map<String, Book> map = svc.mostExpensiveByTag(books);
    assertThat(map.get("craft").title(), is("Refactoring"));
  }

  @Test
  void qualifiedAuthors_ok() {
    var authors = svc.qualifiedAuthors(books);
    assertThat(authors, contains("Eric Evans", "Joshua Bloch", "Martin Fowler"));
  }
}
