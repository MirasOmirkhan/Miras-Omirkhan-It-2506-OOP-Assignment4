import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Member> list = new ArrayList<>();

        list.add(new Member(1, "Arman", 6));
        list.add(new StudentMember(2, "Aruzhan", 12, 30));
        list.add(new PremiumMember(3, "Dias", 24, 10));
        list.add(new Trainer(4, "Nurlan", 0, "Senior"));

        // ПОЛИМОРФИЗМ
        for (Member m : list) {
            m.train();
        }
    }
}