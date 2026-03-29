# Online Library System

A console-based Java application for managing a library. Built as a design patterns practice project — no frameworks, pure Java.

---

## What It Does

- Borrow, reserve, and return books with proper state management
- Automatically notifies users and email service when a book's status changes
- Search books by title, author, or genre
- Format search results with stackable decorators
- Single library instance managing all books and users

---

## Design Patterns Used

| Pattern | Where |
|---------|-------|
| Singleton | LibrarySystem — one instance across the app |
| Builder | Book creation with required and optional fields |
| State | Book availability — Available, Borrowed, Reserved |
| Observer | Users and EmailService notified on state changes |
| Strategy | Swappable search algorithms — title, author, genre |
| Decorator | Stackable result formatters — genre, year, state |

---

## Project Structure
```
src/main/java/com/library/
├── LibraryApplication.java
├── domain/
│   ├── Book.java                 (Builder inside)
│   └── LibraryUser.java          (Observer)
├── state/
│   ├── BookState.java            (interface)
│   ├── AvailableState.java
│   ├── BorrowedState.java
│   └── ReservedState.java
├── observer/
│   ├── Observer.java             (interface)
│   ├── Observable.java           (base class)
│   └── EmailService.java
├── search/
│   ├── SearchStrategy.java       (interface)
│   ├── TitleSearchStrategy.java
│   ├── AuthorSearchStrategy.java
│   ├── GenreSearchStrategy.java
│   └── LibrarySearch.java        (context)
├── formatter/
│   ├── ResultFormatter.java      (interface)
│   ├── SimpleFormatter.java      (base)
│   ├── GenreDecorator.java
│   ├── YearDecorator.java
│   └── StateDecorator.java
└── system/
    └── LibrarySystem.java        (Singleton)
```

---

## How to Run

1. Clone the repository
2. Open in IntelliJ or any Java IDE
3. Make sure Java 17 is installed
4. Run `LibraryApplication.java`

---

## Example Output
```
[NOTIFICATION] Book 'Clean Code' is now Borrowed
[EMAIL to giorgi@email.com]: [NOTIFICATION] Book 'Clean Code' is now Borrowed
[NOTIFICATION] Book 'Clean Code' is already Borrowed
[EMAIL to giorgi@email.com]: [NOTIFICATION] Book 'Clean Code' is already Borrowed
Book 'Clean Code' returned
[NOTIFICATION] Book 'Clean Code' is returned
[EMAIL to giorgi@email.com]: [NOTIFICATION] Book 'Clean Code' is returned
Clean Code | Robert Martin | 2008 | Available
```

---

## Technologies

Java 17, Maven

---

## What I Learned

This project helped me understand how design patterns work together in a real system rather than in isolation. The most interesting part was combining State with Observer — every state transition automatically triggers notifications without the Book class knowing anything about who's listening.