import java.util.Arrays;
import java.util.List;

public class Teacher extends Person {
    private String subject;
    private static final List<String> VALID_SUBJECTS = Arrays.asList(
        "ITALIAN", "MATHEMATICS", "SCIENCES", "HISTORY", "GEOGRAPHY", "ENGLISH", "ART", "MUSIC", "PHYSICAL EDUCATION"
    );

    public Teacher(String name, String surname, int birthYear, String subject) {
        super(name, surname, birthYear);
        setSubject(subject);
    }

    @Override
    public boolean isValidBirthYear(int year) {
        return year >= 1965 && year <= 1995;
    }

    public void setSubject(String subject) {
        if (subject == null) {
            throw new IllegalArgumentException("Subject cannot be null.");
        }
        String normalized = subject.trim().toUpperCase();
        if (!VALID_SUBJECTS.contains(normalized)) {
            throw new IllegalArgumentException("Invalid subject. Allowed: " + VALID_SUBJECTS);
        }
        this.subject = normalized;
    }

    public String getSubject() {
        return subject;
    }

    @Override
    public String toString() {
        return "Teacher: " + getName() + " " + getSurname() + 
               " | Birth Year: " + getBirthYear() + 
               " | Subject: " + subject;
    }
}