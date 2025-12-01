package br.university.atendimento;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AttendanceHistory {
    private final List<String> records = new ArrayList<>();

    public void record(String sectorName, User user) {
        records.add(sectorName + " -> " + user.toString());
    }

    public List<String> getRecords() {
        return Collections.unmodifiableList(records);
    }

    public String getLast() {
        if (records.isEmpty()) return null;
        return records.get(records.size() - 1);
    }

    @Override
    public String toString() {
        if (records.isEmpty()) return "(nenhum atendimento registrado)";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < records.size(); i++) {
            sb.append(i + 1).append(". ").append(records.get(i)).append('\n');
        }
        return sb.toString();
    }
}
