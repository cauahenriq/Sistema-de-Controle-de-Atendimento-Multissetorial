package br.university.atendimento;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class AcademicOffice extends Sector {
    private final PriorityQueue<User> pq = new PriorityQueue<>(Comparator.comparingInt(User::getPriority));

    public AcademicOffice(String name, AttendanceHistory history) {
        super(name, history);
    }

    @Override
    public void register(User user) {
        pq.add(user);
    }

    @Override
    public User attend() {
        User u = pq.poll();
        if (u != null) {
            lastAttended = u;
            history.record(getName(), u);
        }
        return u;
    }

    @Override
    public String getStructureState() {
        // mostrar em ordem de prioridade sem alterar a fila original
        List<User> copy = new ArrayList<>(pq);
        copy.sort(Comparator.comparingInt(User::getPriority));
        return copy.toString();
    }
}
