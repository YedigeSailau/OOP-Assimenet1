public class Main {
    public static void main(String[] args) {

        System.out.println("=== Gym Management System ===\n");

        Member m1 = new Member(1, "Aruzhan", 20, "Premium");
        Member m2 = new Member();
        Trainer t1 = new Trainer(100, "Nurlan", "Cardio", 5);
        Trainer t2 = new Trainer();
        WorkoutSession s1 = new WorkoutSession(501, "Aruzhan", "Nurlan", 60);

        System.out.println("--- MEMBERS ---");
        System.out.println(m1);
        System.out.println(m2);

        System.out.println("\n--- TRAINERS ---");
        System.out.println(t1);
        System.out.println(t2);

        System.out.println("\n--- SESSIONS ---");
        System.out.println(s1);

        System.out.println("\n--- GETTERS TEST ---");
        System.out.println("Member 1 name: " + m1.getName());
        System.out.println("Trainer 1 exp: " + t1.getExperienceYears());
        System.out.println("Session duration: " + s1.getDuration());

        System.out.println("\n--- SETTERS TEST ---");
        m2.setName("Dias");
        m2.setMembershipType("Premium");
        System.out.println("Updated member 2: " + m2);

        System.out.println("\n--- METHOD TESTS ---");
        System.out.println("Is m1 active: " + m1.isActive());
        m1.upgradeMembership("VIP");
        System.out.println("Upgraded m1: " + m1);

        System.out.println("Is t1 experienced: " + t1.isExperienced());
        System.out.println("Can t1 teach Cardio: " + t1.canTeach("Cardio"));

        s1.extendSession(15);
        System.out.println("Extended session: " + s1);
        s1.complete();

        System.out.println("\n=== Program Complete ===");
    }
}
