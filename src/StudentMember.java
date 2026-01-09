public class StudentMember extends Member {

    private int discount;

    public StudentMember(int id, String name, int months, int discount) {
        super(id, name, months);
        this.discount = discount;
    }

    @Override
    public void train() {
        System.out.println("Student " + name +
                " trains with discount " + discount + "%");
    }

    @Override
    public String getType() {
        return "Student";
    }
}