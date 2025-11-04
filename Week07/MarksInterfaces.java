interface InternalMarks {
    int getInternal(String subject);
}
interface ExternalMarks {
    int getExternal(String subject);
}
class Student implements InternalMarks, ExternalMarks {
    private java.util.Map<String,Integer> internal = new java.util.HashMap<>();
    private java.util.Map<String,Integer> external = new java.util.HashMap<>();
    public Student() {
        internal.put("Maths", 20);
        internal.put("CS", 23);
        external.put("Maths", 65);
        external.put("CS", 70);
    }
    public int getInternal(String subject){ return internal.getOrDefault(subject, 0); }
    public int getExternal(String subject){ return external.getOrDefault(subject, 0); }
    public int total(String subject){ return getInternal(subject) + getExternal(subject); }
}
public class MarksInterfaces {
    public static void main(String[] args) {
        Student s = new Student();
        String[] subs = {"Maths","CS"};
        for (String sub: subs) {
            System.out.println(sub + " total = " + s.total(sub));
        }
    }
}
