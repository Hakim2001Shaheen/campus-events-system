# Campus Events and Workshop Management System

A small Java app for keeping track of campus events and workshops. I built it in my free time when I was bored, using an idea from an old university assignment.

## What it does

- Add an event with an ID, name, category, venue, maximum capacity and status
- Reject duplicate IDs, empty fields and invalid numbers
- Search for an event by its ID
- Show a report of all events

## Versions

| Folder | What is in it |
| --- | --- |
| `app` | The main version: `Event` and `EventManager` classes, with a Swing window (`EventGUI`) and a console menu (`Main`) |
| `simple-console` | My first, procedural version: console only, without the report |

## How to run

You need JDK 11 or newer. Run these from the project folder.

The window:

```
javac -d out app/*.java
java -cp out EventGUI
```

The console version of the same app:

```
java -cp out Main
```

The first version:

```
javac -d out simple-console/CampusEventsConsole.java
java -cp out CampusEventsConsole
```

## Things I would improve

- Events are only kept in memory, so they are lost when the program closes
- Events cannot be edited or deleted
- Very long names push the report columns out of line
