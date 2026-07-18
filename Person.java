public abstract class Person {
    private final String name;
    private final String surname;
    private final int birthYear;

    public Person(String name, String surname, int birthYear) {
        if (name == null || name.trim().length() < 2) {
            throw new IllegalArgumentException("Invalid name.");
        }
        if (surname == null || surname.trim().length() < 2) {
            throw new IllegalArgumentException("Invalid surname.");
        }
        if (!isValidBirthYear(birthYear)) {
            throw new IllegalArgumentException("Birth year does not meet the criteria.");
        }
        this.name = name;
        this.surname = surname;
        this.birthYear = birthYear;
    }

    public abstract boolean isValidBirthYear(int year);

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getBirthYear() {
        return birthYear;
    }
}