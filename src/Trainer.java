public class Trainer extends Member {

    private String level; // Junior / Senior

    public Trainer(int id, String name, int months, String level) {
        super(id, name, months);
        this.level = level;
    }

    @Override
    public void train() {
        System.out.println("Trainer " + name +
                " is training gym members");
    }

    @Override
    public String getType() {
        return "Trainer";
    }
}
