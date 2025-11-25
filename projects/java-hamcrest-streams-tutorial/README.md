# Hamcrest + Java Streams


## Jak uruchomić
1. Otwórz IntelliJ IDEA → *Open* → wskaż katalog projektu.
2. Poczekaj aż Maven zsynchronizuje zależności.
3. Uruchom wszystkie testy: z panelu testów lub komendą:
   ```bash
   mvn -q -Dtest=*Test test
   ```

## Co jest w środku
- **Hamcrest** (matchery, własny matcher)
- **JUnit 5**
- **Ćwiczenia na Streams** + referencyjna implementacja `BookServiceImpl`
- Proste klasy domenowe: `Calculator`, `Book`
- Testy pokazujące asercje na kolekcjach, mapach, stringach i wyjątkach


## Struktura
```
src
├── main
│   └── java/com/example/tutorial
│       ├── Calculator.java
│       ├── Book.java
│       ├── BookService.java
│       ├── BookServiceImpl.java
│       └── Util.java
└── test
    └── java/com/example/tutorial
        ├── CalculatorTest.java
        ├── CollectionsAndMapTest.java
        ├── CustomMatcherTest.java
        ├── IsIntegerString.java
        └── BookServiceTest.java
```
