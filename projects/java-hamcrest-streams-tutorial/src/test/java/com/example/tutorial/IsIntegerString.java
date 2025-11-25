package com.example.tutorial;

import org.hamcrest.Description;
import org.hamcrest.TypeSafeMatcher;

public class IsIntegerString extends TypeSafeMatcher<String> {
  @Override
  protected boolean matchesSafely(String s) {
    if (s == null || s.isBlank()) return false;
    try { Integer.parseInt(s); return true; }
    catch (NumberFormatException e) { return false; }
  }

  @Override
  public void describeTo(Description description) {
    description.appendText("a string representing an integer");
  }

  @Override
  protected void describeMismatchSafely(String item, Description mismatchDescription) {
    mismatchDescription.appendText("was \"").appendText(item).appendText("\"");
  }

  public static IsIntegerString isIntegerString() { return new IsIntegerString(); }
}
