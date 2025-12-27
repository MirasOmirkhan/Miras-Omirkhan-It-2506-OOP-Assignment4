public class Member {

    // 1. PRIVATE FIELDS (4)
    private int id;
    private String name;
    private int age;
    private String membershipType;

    // 2. CONSTRUCTOR WITH PARAMETERS
    public Member(int id, String name, int age, String membershipType) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.membershipType = membershipType;
    }

    // 3. DEFAULT CONSTRUCTOR
    public Member() {
        this.id = 0;
        this.name = "Unknown";
        this.age = 0;
        this.membershipType = "None";
    }

    // 4. GETTERS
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

    // 5. SETTERS
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    // 6. ADDITIONAL METHODS (LOGIC)
    public boolean isAdult() {
        return age >= 18;
    }

    public void upgradeMembership(String newType) {
        this.membershipType = newType;
    }

    // 7. toString()
    @Override
    public String toString() {
        return "Member{id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", membershipType='" + membershipType + "'}";
    }
}