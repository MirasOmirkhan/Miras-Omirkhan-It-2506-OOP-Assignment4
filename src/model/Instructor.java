package model;

public class Instructor extends Staff {

    private int clients;

    public Instructor(int id, String name, double salary, int clients) {
        super(id, name, salary);
        setClients(clients);
    }

    @Override
    public void work() {
        System.out.println("Instructor " + name +
                " trains " + clients + " clients");
    }

    @Override
    public String getRole() {
        return "Instructor";
    }

    public void setClients(int clients) {
        if (clients < 0)
            throw new IllegalArgumentException("Clients cannot be negative");
        this.clients = clients;
    }
}
