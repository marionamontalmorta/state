# State Pattern – Document Publishing System

Software Architecture exercise (Master, UPC). A Java application that manages the lifecycle of a document (**Draft → InReview → Published**) using the **State** design pattern. The actions allowed on a document depend on its current state, and invalid actions throw an `IllegalStateException` without modifying the document.

## Project structure

```
state/
├── pom.xml                         Maven build (JUnit 5)
├── src/main/java/
│   ├── Document.java               Context: stores title, content and current state; delegates to the state
│   ├── DocumentState.java          State interface (edit, submit, approve, reject, unpublish, getStatus)
│   ├── DraftState.java             Concrete states: behaviour and transitions of each state
│   ├── InReviewState.java
│   ├── PublishedState.java
│   ├── DocumentStatus.java         Enum used only to query the state (DRAFT, IN_REVIEW, PUBLISHED)
│   └── Main.java                   Example sequence from the assignment
├── src/test/java/
│   └── DocumentTest.java           JUnit 5 test suite (18 tests)
└── docs/
    ├── Exercise State Pattern Mariona Montal.pdf             Written explanation of the design
    ├── state-pattern-uml.drawio    Source of both diagrams (draw.io)
    ├── class-diagram.png           UML class diagram (Context, State, ConcreteState)
    └── state-diagram.png           State-transition diagram
```

## Lifecycle

| Operation | Draft | InReview | Published |
|---|---|---|---|
| `edit(content)` | Update content, stay Draft | Not allowed | Not allowed |
| `submit()` | → InReview | Not allowed | Not allowed |
| `approve()` | Not allowed | → Published | Not allowed |
| `reject()` | Not allowed | → Draft | Not allowed |
| `unpublish()` | Not allowed | Not allowed | → Draft |

"Not allowed" operations throw `IllegalStateException` and leave the state, title and content unchanged.

## How to run

Run the example sequence:

```
mvn compile
java -cp target/classes Main
```

Expected output:

```
DRAFT
IN_REVIEW
DRAFT
PUBLISHED
Edit not allowed
Version 3
DRAFT
Version 4
```

Run the tests:

```
mvn test
```

In IntelliJ IDEA: open the project, run `Main` with the green ▶ button, and run the tests with right click on `src/test/java` > **Run 'All Tests'**.

### Test coverage

`DocumentTest` checks the public API only (no concrete state classes, no private fields):

- the initial state of a new document;
- the 15 combinations of the 5 operations in the 3 states (valid operations check status and content; invalid ones use `assertThrows` and check that status, title and content are unchanged);
- a complete publishing cycle with rejection and resubmission;
- two independent documents in different states.

## Author

Mariona Montal
