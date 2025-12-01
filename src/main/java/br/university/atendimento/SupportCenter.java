package br.university.atendimento;

import java.util.LinkedList;
import java.util.Queue;

public class SupportCenter extends Sector {
    private final Queue<User> queue = new LinkedList<>();

    public SupportCenter(String name, AttendanceHistory history) {
        super(name, history);
    }

    @Override
    public void register(User user) {
        queue.add(user);
    }

    @Override
    public User attend() {
        User u = queue.poll();
        if (u != null) {
            lastAttended = u;
            history.record(getName(), u);
        }
        return u;
    }

    @Override
    public String getStructureState() {
        return queue.toString();
    }
}
