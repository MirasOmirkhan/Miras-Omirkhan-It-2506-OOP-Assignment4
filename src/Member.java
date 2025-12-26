public class Member {
    private int id;
    private String name;
    private int age;
    private String membershipType;

    public Member(int id, String name, int age, String membershipType) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.membershipType = membershipType;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public void upgradeMembership(String newType) {
        membershipType = newType;
    }

    public boolean isAdult() {
        return age >= 18;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + age + "," + membershipType;
    }
}