package br.university.atendimento;

public class User {
    private final String id;
    private final String name;
    private final int priority; // menor valor = maior prioridade

    public User(String id, String name) {
        this(id, name, Integer.MAX_VALUE);
    }

    public User(String id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        if (priority == Integer.MAX_VALUE) {
            return name + " (" + id + ")";
        }
        return name + " (" + id + ") [prio=" + priority + "]";
    }
}
