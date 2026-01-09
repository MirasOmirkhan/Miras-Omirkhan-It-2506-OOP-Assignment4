public class PremiumMember extends Member {

    private int sessions;

    public PremiumMember(int id, String name, int months, int sessions) {
        super(id, name, months);
        this.sessions = sessions;
    }

    @Override
    public void train() {
        System.out.println("Premium " + name +
                " trains with personal trainer");
    }

    @Override
    public String getType() {
        return "Premium";
    }
}