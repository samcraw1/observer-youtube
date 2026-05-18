# Observer Pattern — YouTube Channel Example

A minimal Java implementation of the **Observer design pattern** (Gang of Four, behavioral).

The classic example: a `VideoChannel` (the SUBJECT) has a list of `Subscriber`s (the OBSERVERS). When the channel uploads a video, every subscriber is notified automatically. Subscribers can join/leave at any time.

## The pattern in one sentence

> One object (Subject) maintains a list of dependents (Observers) and notifies them automatically when something happens. Observers subscribe and unsubscribe dynamically.

## Files

```
observer-youtube/
├── Subscriber.java       ← OBSERVER interface (must implement update())
├── User.java             ← concrete observer — reacts to notifications
├── VideoChannel.java     ← SUBJECT — holds subscriber list + notifies them
└── Main.java             ← demo
```

## The pattern's heart — the notify loop

In `VideoChannel.notifySubscribers()`:

```java
for (Subscriber s : subscribers) {
    s.update(title);
}
```

That for-each loop **IS** the Observer pattern. One event → many observers notified → each handles it however it wants. The subject doesn't know or care what the observers do with the notification.

## Run it

```bash
javac *.java
java Main
```

Output:

```
SamSZN uploaded video: How to Learn Java Programming
Alice received notification: New video uploaded - How to Learn Java Programming
Bob received notification: New video uploaded - How to Learn Java Programming
Charlie received notification: New video uploaded - How to Learn Java Programming

SamSZN uploaded video: Design Patterns in Java
Alice received notification: New video uploaded - Design Patterns in Java
Charlie received notification: New video uploaded - Design Patterns in Java
```

Bob unsubscribed between uploads — proves observers can join/leave at runtime. The notify loop just skips him because he's no longer in the list.

## Where you've already used Observer (without naming it)

Java Swing is BUILT on Observer:

```java
button.addActionListener(e -> player.play());
//      ↑                ↑
//   subject         observer (lambda)
```

Every `addXListener()` call in Swing is registering an observer to be notified when an event happens. Same exact pattern as this YouTube example, just for keyboard/mouse/timer events instead of video uploads.

## When to use Observer in real code

- UI event handling (button clicks, key presses, mouse moves)
- Stock price changes notifying dashboards
- File system watchers
- Pub/sub messaging
- Game events (player dies → notify HUD, audio, achievements, etc.)
- Anywhere "when X happens, several things should react"

## Tech

- Java 25 (works on Java 11+)
- `java.util.List` / `ArrayList` only — no external dependencies
- ~50 lines total across all 4 files
