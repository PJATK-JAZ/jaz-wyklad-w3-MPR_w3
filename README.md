# Hamcrest + Java Streams — praktyczny tutorial krok po kroku (PL)

---


## Wymagania wstępne

* Java 17+ (zalecane)
* Maven **lub** Gradle
* IDE: IntelliJ IDEA / Eclipse / VS Code z rozszerzeniem Java
* Podstawy JUnit 5 (wystarczy orientacja)

---

## Szybki start — projekt i zależności

### Maven

**`pom.xml`** (fragment):

```xml
<dependencies>
  <!-- JUnit 5 -->
  <dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.11.0</version>
    <scope>test</scope>
  </dependency>

  <!-- Hamcrest (core + library z bogatym zbiorem matcherów) -->
  <dependency>
    <groupId>org.hamcrest</groupId>
    <artifactId>hamcrest</artifactId>
    <version>3.0</version>
    <scope>test</scope>
  </dependency>
</dependencies>

<build>
  <plugins>
    <plugin>
      <groupId>org.apache.maven.plugins</groupId>
      <artifactId>maven-surefire-plugin</artifactId>
      <version>3.2.5</version>
      <configuration>
        <useModulePath>false</useModulePath>
      </configuration>
    </plugin>
  </plugins>
</build>
```

### Gradle (Kotlin DSL)

**`build.gradle.kts`** (fragment):

```kotlin
dependencies {
  testImplementation("org.junit.jupiter:junit-jupiter:5.11.0")
  testImplementation("org.hamcrest:hamcrest:3.0")
}

tasks.test {
  useJUnitPlatform()
}
```

> 💡 **Uwaga:** Od JUnit 5 możesz śmiało używać Hamcrest równolegle z `Assertions.assertThat` z AssertJ. W tym tutorialu skupiamy się jednak na Hamcrest.

---

## Pierwsze testy z Hamcrest

Załóżmy klasę `Calculator`:

```java
public class Calculator {
  public int add(int a, int b) { return a + b; }
  public double div(int a, int b) { return (double) a / b; }
}
```

Napiszmy prosty test:

```java
import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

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
}
```

**Co tu się dzieje?**

* `assertThat(actual, matcher)` — serce Hamcrest.
* `is(5)` to syntactic sugar dla `equalTo(5)`.
* `allOf(...)` łączy matchery (wszystkie muszą przejść).
* `closeTo` pozwala asercję z tolerancją dla `double`/`float`.

---

## Najczęściej używane matchery

Poniżej krótka ściąga (importuj z `org.hamcrest.Matchers.*`).

### Równość / tożsamość

```java
assertThat(name, is("Kasia"));
assertThat(id, equalTo(123));
assertThat(obj, sameInstance(ref));
assertThat(obj, not(sameInstance(new Object())));
```

### Kolekcje i tablice

```java
assertThat(list, hasSize(3));
assertThat(list, contains("a", "b", "c"));           // kolejność ma znaczenie
assertThat(list, containsInAnyOrder("c", "a", "b")); // kolejność bez znaczenia
assertThat(list, hasItem("b"));
assertThat(list, everyItem(startsWith("pre")));

Map<String, Integer> m = Map.of("a",1, "b",2);
assertThat(m, hasEntry("a", 1));
assertThat(m, hasKey("b"));
assertThat(m, hasValue(2));
```

### Łańcuchy znaków

```java
assertThat(s, startsWith("Hello"));
assertThat(s, endsWith("!"));
assertThat(s, containsString("world"));
assertThat(s.trim(), blankOrNullString());
```

### Liczby

```java
assertThat(x, greaterThan(10));
assertThat(x, closeTo(100.0, 0.01));
```

### Wyjątki (z JUnit 5 + Hamcrest)

Użyj `assertThrows` z JUnit do *wyłapania* wyjątku, a matchery do *asercji komunikatu*:

```java
import static org.junit.jupiter.api.Assertions.assertThrows;

Exception ex = assertThrows(IllegalArgumentException.class, () -> doStuff(null));
assertThat(ex.getMessage(), containsString("null"));
```

---

## Hamcrest w praktyce — asercje kolekcji, wyjątków i map

Poniższe przykłady pokazują, jak pisać czytelne testy danych struktur.

```java
record User(String name, int age) {}

@Test
void users_collection_examples() {
  List<User> users = List.of(new User("Ala", 20), new User("Bartek", 31), new User("Celina", 25));

  // asercje na rozmiar i elementy
  assertThat(users, hasSize(3));
  assertThat(users.stream().map(User::name).toList(), contains("Ala", "Bartek", "Celina"));

  // każdy użytkownik pełnoletni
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
```

---

## Tworzenie własnego matchera

Czasami standardowe matchery nie wystarczają. Przykład: sprawdźmy, czy łańcuch jest liczbą całkowitą.

```java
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
```

Użycie w teście:

```java
import static your.pkg.IsIntegerString.isIntegerString;

@Test
void custom_matcher_example() {
  assertThat("42", isIntegerString());
  assertThat("abc", not(isIntegerString()));
}
```

**Wskazówki:**

* Dziedzicz po `TypeSafeMatcher<T>`, by uniknąć rzutowań.
* Zadbaj o dobre `describeTo` i `describeMismatchSafely` — komunikaty błędów będą czytelne.

---

## Dobre praktyki

* **Jedna intencja na test** — nazwa testu powinna mówić *co* sprawdzamy.
* **Czytelne komunikaty** — Hamcrest już w tym pomaga. Dla własnych matcherów opisuj *oczekiwanie* i *mismatch*.
* **Unikaj logiki w asercjach** — lepiej przekształcić dane wcześniej (np. `map(User::name).toList()`).
* **Zestawy danych** — dla powtarzalnych przypadków rozważ parametrized tests (JUnit `@ParameterizedTest`).
* **Stabilność** — dla `double` używaj `closeTo` zamiast `equalTo`.

---


## Cheat sheet: Hamcrest + Streams

### Hamcrest

* `assertThat(x, is(y))`, `not()`, `allOf()`, `anyOf()`
* Kolekcje: `hasSize`, `contains`, `containsInAnyOrder`, `hasItem`, `everyItem`
* Mapy: `hasEntry`, `hasKey`, `hasValue`
* Stringi: `startsWith`, `endsWith`, `containsString`, `blankOrNullString`
* Liczby: `greaterThan`, `closeTo`
* Wyjątki: z JUnit `assertThrows`, potem asercja komunikatu `containsString`
* Własne matchery: rozszerz `TypeSafeMatcher<T>`

### Streams

* Tworzenie: `list.stream()`, `Stream.of(...)`
* Transformacje: `map`, `flatMap`, `filter`, `peek`
* Agregacje: `reduce`, `collect`, `count`, `average`, `sum`
* Kolektory: `groupingBy`, `mapping`, `toList`, `toSet`, `joining`
* Porządkowanie: `sorted`, `Comparator.comparing`, `thenComparing`
* Różne: `distinct`, `limit`, `skip`

---

**Powodzenia!** Uruchom testy komendą:

* Maven: `mvn -q -Dtest=*Test test`
* Gradle: `./gradlew test`
