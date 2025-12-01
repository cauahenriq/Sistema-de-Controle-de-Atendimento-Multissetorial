package br.university.atendimento;

public abstract class Sector {
    private final String name;
    protected final AttendanceHistory history;
    protected User lastAttended;

    protected Sector(String name, AttendanceHistory history) {
        this.name = name;
        this.history = history;
    }

    public String getName() {
        return name;
    }

    public abstract void register(User user);

    public abstract User attend();

    public User getLastAttended() {
        return lastAttended;
    }

    public abstract String getStructureState();
}
