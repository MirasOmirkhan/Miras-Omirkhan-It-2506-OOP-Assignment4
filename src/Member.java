public class Member {

    protected int id;
    protected String name;
    protected int months;

    public Member(int id, String name, int months) {
        this.id = id;
        this.name = name;
        this.months = months;
    }

    public void train() {
        System.out.println(name + " is training.");
    }

    public String getType() {
        return "Member";
    }

    @Override
    public String toString() {
        return getType() + ": " + name + ", months = " + months;
    }
}