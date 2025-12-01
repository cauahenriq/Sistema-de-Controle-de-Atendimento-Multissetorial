package br.university.atendimento;

import java.util.ArrayDeque;
import java.util.Deque;

public class ProjectLab extends Sector {
    private final Deque<User> stack = new ArrayDeque<>();

    public ProjectLab(String name, AttendanceHistory history) {
        super(name, history);
    }

    @Override
    public void register(User user) {
        stack.push(user); // last-in
    }

    @Override
    public User attend() {
        User u = stack.poll(); // pop
        if (u != null) {
            lastAttended = u;
            history.record(getName(), u);
        }
        return u;
    }

    @Override
    public String getStructureState() {
        return stack.toString();
    }
}
