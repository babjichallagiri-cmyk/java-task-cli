# java-task-cli

A small command-line task manager written in plain Java 17 (no dependencies). Tasks are saved to `~/.tasks.tsv`.

## Run
```bash
java src/Main.java add Buy groceries
java src/Main.java list
java src/Main.java done 1
java src/Main.java delete 1
```

## Concepts used
Java records, switch expressions, streams, `java.nio.file` for persistence.

## Ideas for next steps
- JSON storage, due dates, priorities
- Unit tests with JUnit 5
