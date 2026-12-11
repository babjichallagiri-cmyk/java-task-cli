import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Main {
    private static final Path STORE = Path.of(System.getProperty("user.home"), ".tasks.tsv");

    record Task(int id, boolean done, String title) {}

    public static void main(String[] args) throws IOException {
        if (args.length == 0) { usage(); return; }
        List<Task> tasks = load();
        switch (args[0]) {
            case "add" -> {
                if (args.length < 2) { usage(); return; }
                int id = tasks.stream().mapToInt(Task::id).max().orElse(0) + 1;
                tasks.add(new Task(id, false, String.join(" ", Arrays.copyOfRange(args, 1, args.length))));
                save(tasks);
                System.out.println("Added task " + id);
            }
            case "list" -> {
                if (tasks.isEmpty()) System.out.println("No tasks.");
                tasks.forEach(t -> System.out.printf("%d. [%s] %s%n", t.id(), t.done() ? "x" : " ", t.title()));
            }
            case "done", "delete" -> {
                if (args.length < 2) { usage(); return; }
                int id = Integer.parseInt(args[1]);
                boolean found = tasks.stream().anyMatch(t -> t.id() == id);
                if (!found) { System.out.println("No task " + id); return; }
                List<Task> updated = new ArrayList<>();
                for (Task t : tasks) {
                    if (t.id() != id) updated.add(t);
                    else if (args[0].equals("done")) updated.add(new Task(t.id(), true, t.title()));
                }
                save(updated);
                System.out.println(args[0].equals("done") ? "Completed " + id : "Deleted " + id);
            }
            default -> usage();
        }
    }

    static void usage() {
        System.out.println("Usage: java src/Main.java <add <title> | list | done <id> | delete <id>>");
    }

    static List<Task> load() throws IOException {
        List<Task> out = new ArrayList<>();
        if (!Files.exists(STORE)) return out;
        for (String line : Files.readAllLines(STORE)) {
            String[] p = line.split("\t", 3);
            if (p.length == 3) out.add(new Task(Integer.parseInt(p[0]), p[1].equals("1"), p[2]));
        }
        return out;
    }

    static void save(List<Task> tasks) throws IOException {
        List<String> lines = tasks.stream()
            .map(t -> t.id() + "\t" + (t.done() ? "1" : "0") + "\t" + t.title())
            .toList();
        Files.write(STORE, lines);
    }
}
