# ⚙️ Event Processing System — Design Patterns Mini Project

A Java mini project that demonstrates how design patterns can organize an event processing system.

The program processes events, applies optional transformations, simulates saving the result, runs event-type-specific behavior, and notifies observers.

## 🎯 Project Goal

This project was created to practice applying design patterns to common software design problems, such as:

- Keeping the event processing flow organized.
- Separating behavior for different event types.
- Combining optional data transformations.
- Reusing event configurations.
- Separating notifications from the main processor.
- Managing reusable connections.

## 🔄 How the Project Works

1. `Main.java` creates observers, a connection pool, and the event processor.
2. `EventPrototypeRegistry` creates events from saved prototypes.
3. `EventProcessorProxy` checks the event and delegates it to the processor.
4. `EventProcessingTemplate` runs the processing steps in a fixed order.
5. The event is transformed, assigned an ID, and passed to the simulated database.
6. A strategy handles the event type.
7. Observers are notified after processing.

```mermaid
flowchart TD
    Main --> Prototype[Create event from prototype]
    Prototype --> Proxy[EventProcessorProxy]
    Proxy --> Template[EventProcessingTemplate]
    Template --> Transform[Transform event data]
    Transform --> Save[Save through Database and ConnectionPool]
    Save --> Strategy[Run event type strategy]
    Strategy --> Observers[Notify observers]
```

## 🧩 Design Patterns Used

| Pattern | Where it is used | Purpose |
|---|---|---|
| **Template Method** | `EventProcessingTemplate`, `DefaultEventProcessor` | Defines the processing order: validate, transform, assign an ID, save, handle the event type, and notify observers. |
| **Strategy** | `EventTypeStrategy`, `UserEventStrategy`, `SystemEventStrategy`, `SecurityEventStrategy` | Gives each event type its own processing behavior. |
| **Factory** | `EventStrategyFactory` | Selects the strategy for `USER`, `SYSTEM`, or `SECURITY` events. |
| **Proxy** | `EventProcessorProxy` | Adds a null check, a message for security events, and processing-time logging. |
| **Prototype** | `Prototype`, `EventPrototypeRegistry` | Creates new events by copying a configured event prototype. |
| **Observer** | `EventPublisher` and observer classes | Notifies the logger, dashboard, and security monitor after an event is processed. |
| **Decorator** | `TransformerDecorator` and transformer classes | Adds optional metadata, encryption labels, or compression labels to event data. |
| **Object Pool** | `ConnectionPool` | Reuses simulated database connections instead of creating one for every save. |

## 🧱 Main Components

### Event Processing

`DefaultEventProcessor` extends `EventProcessingTemplate` and connects the database, strategy factory, event publisher, and transformer factory.

The repository also contains an `EventProcessor` class with a direct processing implementation. The `Main` class uses `DefaultEventProcessor` through `EventProcessorProxy`.

### Event Strategies

`EventStrategyFactory` supports these event types:

- `USER`
- `SYSTEM`
- `SECURITY`

Each type is handled by a separate strategy class.

### Data Transformations

`TransformerFactory` builds a transformation chain based on event settings:

- `EncryptDecorator`
- `CompressDecorator`
- `MetadataDecorator`

These transformations are examples: they wrap the text with labels such as `ENC(...)` and `CMP(...)`. They do **not** perform real encryption or compression.

### Connection Pool

`Database` requests a connection from `ConnectionPool`, saves the data, and releases the connection afterward. `DbConnection` simulates saving by printing the result to the console; it does not connect to a real database.

## 🧪 Example Events

The `Main` class creates two events from prototypes:

- A `USER` event with encryption and metadata enabled.
- A `SECURITY` event with compression enabled.

The program prints messages showing the event processing steps, simulated database save, strategy behavior, observer notifications, and proxy timing.

The repository also includes `UMLDiagram2.png` and the assignment document `Advanced SWE-Assignemt2docx.pdf`.

## ✨ What I Learned

This project helped me practice combining design patterns to make an event processing flow easier to extend and understand. It also demonstrates how patterns such as Strategy, Observer, Decorator, and Template Method can work together.
