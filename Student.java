import java.time.LocalDate;

public class Student extends Person implements Certificate {
    private int schoolClass;
    private char section;
    private String matricola;
    private int certYear;
    private String doctorSurname;

    private static int progressiveCounter = 1;

    public Student(String name, String surname, int birthYear, int schoolClass, char section) {
        super(name, surname, birthYear);
        setSchoolClass(schoolClass);
        setSection(section);
        generateMatricola();
    }

    @Override
    public boolean isValidBirthYear(int year) {
        int currentYear = LocalDate.now().getYear();
        int age = currentYear - year;
        return age >= 5 && age <= 15;
    }

    public void setSchoolClass(int schoolClass) {
        if (schoolClass < 1 || schoolClass > 5) {
            throw new IllegalArgumentException("Primary school classes must be between 1 and 5.");
        }
        this.schoolClass = schoolClass;
    }

    public void setSection(char section) {
        char upperSection = Character.toUpperCase(section);
        if (upperSection < 'A' || upperSection > 'D') {
            throw new IllegalArgumentException("Invalid section. Must be A, B, C, or D.");
        }
        this.section = upperSection;
    }

    private void generateMatricola() {
        String yearPart = String.valueOf(getBirthYear());
        if (yearPart.length() >= 2) {
            yearPart = yearPart.substring(yearPart.length() - 2);
        }
        String counterPart = String.format("%03d", progressiveCounter);
        progressiveCounter = (progressiveCounter + 1) % 1000;
        this.matricola = yearPart + counterPart + section;
    }

    @Override
    public void setMedicalCertificate(int year, String doctorSurname) {
        int currentYear = LocalDate.now().getYear();
        if (year < currentYear - 5 || year > currentYear) {
            throw new IllegalArgumentException("Invalid certificate year.");
        }
        if (doctorSurname == null || doctorSurname.trim().length() < 2) {
            throw new IllegalArgumentException("Invalid doctor surname.");
        }
        this.certYear = year;
        this.doctorSurname = doctorSurname;
    }

    @Override
    public int getCertificateYear() {
        return certYear;
    }

    @Override
    public String getDoctorSurname() {
        return doctorSurname;
    }

    public int getSchoolClass() {
        return schoolClass;
    }

    public char getSection() {
        return section;
    }

    public String getMatricola() {
        return matricola;
    }

    @Override
    public String toString() {
        return "Student: " + getName() + " " + getSurname() + 
               " | Birth Year: " + getBirthYear() + 
               " | Class: " + schoolClass + section + 
               " | Matricola: " + matricola + 
               " | Certificate: " + certYear + " (Dr. " + doctorSurname + ")";
    }
}