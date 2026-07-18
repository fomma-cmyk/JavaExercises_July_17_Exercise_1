import java.time.LocalDate;

public class AssociateClub implements Certificate {
    private final String name;
    private final String surname;
    private int certYear;
    private String doctorSurname;

    public AssociateClub(String name, String surname) {
        if (name == null || name.trim().length() < 2) {
            throw new IllegalArgumentException("Invalid name.");
        }
        if (surname == null || surname.trim().length() < 2) {
            throw new IllegalArgumentException("Invalid surname.");
        }
        this.name = name;
        this.surname = surname;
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

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    @Override
    public String toString() {
        return "Club Member: " + name + " " + surname + 
               " | Certificate: " + certYear + " (Dr. " + doctorSurname + ")";
    }
}