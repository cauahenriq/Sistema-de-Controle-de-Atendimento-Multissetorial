package br.university.atendimento;

public class Main {
    public static void main(String[] args) {
        AttendanceHistory history = new AttendanceHistory();

        SupportCenter support = new SupportCenter("Central de Suporte", history);
        ProjectLab lab = new ProjectLab("Laboratório de Projetos", history);
        AcademicOffice secret = new AcademicOffice("Secretaria Acadêmica", history);

        // registrar usuários
        support.register(new User("S001", "Alice"));
        support.register(new User("S002", "Bruno"));

        lab.register(new User("P001", "Carlos"));
        lab.register(new User("P002", "Daniela"));

        secret.register(new User("A001", "Eduarda", 2));
        secret.register(new User("A002", "Fernando", 1));
        secret.register(new User("A003", "Gisele", 3));

        // realizar atendimentos
        System.out.println("Atendendo na Central de Suporte: " + support.attend());
        System.out.println("Atendendo no Laboratório de Projetos: " + lab.attend());
        System.out.println("Atendendo na Secretaria Acadêmica: " + secret.attend());

        // consultar último atendido por setor
        System.out.println("Último atendido (suporte): " + support.getLastAttended());
        System.out.println("Último atendido (lab): " + lab.getLastAttended());
        System.out.println("Último atendido (secretaria): " + secret.getLastAttended());

        // histórico geral
        System.out.println("\nHistórico geral de atendimentos:");
        System.out.println(history.toString());

        // estado atual das estruturas
        System.out.println("Estado atual das estruturas:");
        System.out.println(support.getName() + ": " + support.getStructureState());
        System.out.println(lab.getName() + ": " + lab.getStructureState());
        System.out.println(secret.getName() + ": " + secret.getStructureState());
    }
}
