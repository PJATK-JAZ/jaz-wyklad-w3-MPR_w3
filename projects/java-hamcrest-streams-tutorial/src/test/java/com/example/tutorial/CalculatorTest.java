package com.example.tutorial;

import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
  private final Calculator calc = new Calculator();

  @Test
  void add_shouldReturnSum() {
    int sum = calc.add(2, 3);
    assertThat(sum, is(5));
    assertThat(sum, greaterThan(4));
    assertThat(sum, allOf(greaterThanOrEqualTo(5), lessThan(10)));
  }

  @Test
  void div_shouldBeCloseToDouble() {
    double result = calc.div(1, 3);
    assertThat(result, closeTo(0.3333, 0.001));
  }

  @Test
  void exception_message_shouldContainNull() {
    Exception ex = assertThrows(IllegalArgumentException.class, () -> Util.doStuff(null));
    assertThat(ex.getMessage(), containsString("null"));
  }
}
