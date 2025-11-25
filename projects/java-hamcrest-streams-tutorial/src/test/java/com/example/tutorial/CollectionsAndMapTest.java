package com.example.tutorial;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

class CollectionsAndMapTest {

  record User(String name, int age) {}

  @Test
  void users_collection_examples() {
    List<User> users = List.of(new User("Ala", 20), new User("Bartek", 31), new User("Celina", 25));

    assertThat(users, hasSize(3));
    assertThat(users.stream().map(User::name).toList(), contains("Ala", "Bartek", "Celina"));
    assertThat(users.stream().map(User::age).toList(), everyItem(greaterThanOrEqualTo(18)));
  }

  @Test
  void map_examples() {
    Map<String, Integer> scores = new HashMap<>();
    scores.put("Ala", 10);
    scores.put("Bartek", 15);

    assertThat(scores, hasKey("Ala"));
    assertThat(scores, hasEntry("Bartek", 15));
    assertThat(scores.values(), everyItem(greaterThan(5)));
  }

  @Test
  void string_examples() {
    String s = "Hello world!";
    assertThat(s, startsWith("Hello"));
    assertThat(s, endsWith("!"));
    assertThat(s, containsString("world"));
  }
}
