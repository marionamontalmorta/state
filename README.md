# State Pattern – Document Publishing System

Software Architecture exercise (Master, UPC). A Java application that manages the lifecycle of a document using the **State** design pattern. A document can be **Draft**, **InReview**, **Published** or, in the optional extension, **Archived**. The actions allowed on a document depend on its current state, and invalid actions throw an `IllegalStateException` without modifying the document.

## Project structure

```
state/
├── pom.xml                                   Maven build (JUnit 5)
├── README.md
├── src/
│   ├── main/java/
│   │   ├── Document.java                     Context: title, content and current state; delegates to the state
│   │   ├── DocumentState.java                State: interface with the state-dependent operations
│   │   ├── DraftState.java                   ConcreteState
│   │   ├── InReviewState.java                ConcreteState
│   │   ├── PublishedState.java               ConcreteState
│   │   ├── ArchivedState.java                ConcreteState (optional extension)
│   │   ├── DocumentStatus.java               Enum used only to query the state
│   │   └── Main.java                         Example sequence from the assignment
│   └── test/java/
│       └── DocumentTest.java                 JUnit 5 test suite (31 tests)
└── docs/
    ├── Exercise State Pattern Mariona Montal.pdf   Written explanation of the design
    ├── state-pattern-uml.drawio              Diagrams of the base system (draw.io source)
    ├── class-diagram.png                     UML class diagram, base system
    ├── state-diagram.png                     State-transition diagram, base system
    ├── state-pattern-uml-extension.drawio    Diagrams including the Archived state (draw.io source)
    ├── class-diagram-extension.png           UML class diagram, with Archived
    └── state-diagram-extension.png           State-transition diagram, with Archived
```

## State pattern participants

| Role | Class |
|---|---|
| Context | `Document` |
| State | `DocumentState` |
| ConcreteState | `DraftState`, `InReviewState`, `PublishedState`, `ArchivedState` |

`Document` forwards every operation to its current state (for example `state.submit(this)`) and contains no `if`, `switch` or `instanceof` on the state. Each concrete state decides what the operation does and performs the transition with `document.setState(...)`. `setState` and `setContent` are package-private, so clients cannot skip the rules. `DocumentStatus` is only a read-only value returned by `getStatus()`.

## Lifecycle

| Operation | Draft | InReview | Published | Archived |
|---|---|---|---|---|
| `edit(content)` | Update content, stay Draft | Not allowed | Not allowed | Not allowed |
| `submit()` | → InReview | Not allowed | Not allowed | Not allowed |
| `approve()` | Not allowed | → Published | Not allowed | Not allowed |
| `reject()` | Not allowed | → Draft | Not allowed | Not allowed |
| `unpublish()` | Not allowed | Not allowed | → Draft | Not allowed |
| `archive()` | Not allowed | Not allowed | → Archived | Not allowed |
| `restore()` | Not allowed | Not allowed | Not allowed | → Published |

"Not allowed" operations throw `IllegalStateException` and leave the state, title and content unchanged. The Archived column and the `archive()` / `restore()` rows belong to the optional extension.

## Requirements

- Java 11 or later
- Maven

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

## Test coverage

`DocumentTest` checks the public API only: it does not use the concrete state classes or private fields. Every test starts from a new document, prepared with valid public operations when another state is needed.

| Group | Tests |
|---|---|
| Initial state of a new document | 1 |
| 5 operations × 3 states (Draft, InReview, Published) | 15 |
| Complete publishing cycle with rejection and resubmission | 1 |
| Two independent documents in different states | 1 |
| Extension: `archive()` and `restore()` in the 4 states | 8 |
| Extension: the 5 original operations in Archived | 5 |
| **Total** | **31** |

Valid operations check the resulting status and content. Invalid operations use `assertThrows(IllegalStateException.class, ...)` and then check that status, title and content are unchanged.

## Documentation

The written explanation ([`docs/Exercise State Pattern Mariona Montal.pdf`](docs/Exercise%20State%20Pattern%20Mariona%20Montal.pdf)) covers delegation, transition management, how invalid operations preserve the document data, and the changes required by the Archived extension.

## Author

Mariona Montal
