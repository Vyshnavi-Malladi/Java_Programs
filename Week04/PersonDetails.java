public class PersonDetails {
    void personalDetails() {
        System.out.println("Name: Alice");
        System.out.println("Age: 22");
        System.out.println("City: Hyderabad");
    }
    void qualificationDetails() {
        System.out.println("Degree: B.Tech (CSE)");
        System.out.println("Year: 2025");
        System.out.println("CGPA: 8.7");
    }
    public static void main(String[] args) {
        PersonDetails p = new PersonDetails();
        p.personalDetails();
        p.qualificationDetails();
    }
}
