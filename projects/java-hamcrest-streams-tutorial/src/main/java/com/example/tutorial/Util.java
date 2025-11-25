package com.example.tutorial;

public class Util {
  public static void doStuff(String arg) {
      if (arg == null) throw new IllegalArgumentException("arg cannot be null");
  }
}
