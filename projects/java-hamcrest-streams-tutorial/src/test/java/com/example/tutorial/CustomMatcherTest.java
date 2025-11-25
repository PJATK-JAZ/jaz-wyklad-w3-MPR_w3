package com.example.tutorial;

import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static com.example.tutorial.IsIntegerString.isIntegerString;

class CustomMatcherTest {

  @Test
  void custom_matcher_example() {
    assertThat("42", isIntegerString());
    assertThat("abc", not(isIntegerString()));
  }
}
