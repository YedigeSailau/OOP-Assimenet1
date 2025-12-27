public class Member {
    private int memberId;
    private String name;
    private int age;
    private String membershipType;

    public Member(int memberId, String name, int age, String membershipType) {
        this.memberId = memberId;
        this.name = name;
        this.age = age;
        this.membershipType = membershipType;
    }

    public Member() {
        this.memberId = 0;
        this.name = "Unknown";
        this.age = 0;
        this.membershipType = "Basic";
    }

    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getMembershipType() { return membershipType; }

    public void setMemberId(int memberId) { this.memberId = memberId; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType; }

    public boolean isActive() { return !membershipType.equals("Expired"); }

    public void upgradeMembership(String newType) { this.membershipType = newType; }

    @Override
    public String toString() {
        return "Member{id=" + memberId + ", name='" + name + "', age=" + age +
                ", membership='" + membershipType + "'}";
    }
}
