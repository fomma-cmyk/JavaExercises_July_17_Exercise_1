import java.util.ArrayList;
import java.util.Scanner;

public class School {
    private static final ArrayList<Student> studentsList = new ArrayList<>();
    private static final ArrayList<Teacher> teachersList = new ArrayList<>();
    private static final ArrayList<AssociateClub> membersList = new ArrayList<>();

    private static final Scanner stringScanner = new Scanner(System.in);
    private static final Scanner numScanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== SCHOOL & CLUB GESTION ===");
            System.out.println("1. Insert a student");
            System.out.println("2. Insert a teacher");
            System.out.println("3. Insert a club member");
            System.out.println("4. Print all students");
            System.out.println("5. Print all teachers");
            System.out.println("6. Print all club members");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = numScanner.nextInt();

            switch (choice) {
                case 1 -> insertStudent();
                case 2 -> insertTeacher();
                case 3 -> insertMember();
                case 4 -> printStudents();
                case 5 -> printTeachers();
                case 6 -> printMembers();
                case 7 -> running = false;
                default -> System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private static void insertStudent() {
        System.out.println("\n--- INSERT STUDENT ---");
        String name, surname;
        int birthYear, schoolClass;
        char section;

        while (true) {
            System.out.print("First Name: ");
            name = stringScanner.nextLine();
            if (name.trim().length() >= 2) {
                break;
            }
            System.out.println("Name must be at least 2 characters.");
        }

        while (true) {
            System.out.print("Last Name: ");
            surname = stringScanner.nextLine();
            if (surname.trim().length() >= 2) {
                break;
            }
            System.out.println("Surname must be at least 2 characters.");
        }

        System.out.print("Birth Year: ");
        birthYear = numScanner.nextInt();

        Student temp;
        try {
            temp = new Student(name, surname, birthYear, 1, 'A');
        } catch (IllegalArgumentException e) {
            System.out.println("Registration rejected: " + e.getMessage());
            return;
        }

        while (true) {
            try {
                System.out.print("School Class (1-5): ");
                schoolClass = numScanner.nextInt();
                temp.setSchoolClass(schoolClass);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.print("Section (A-D): ");
                section = stringScanner.nextLine().charAt(0);
                temp.setSection(section);
                break;
            } catch (IllegalArgumentException | StringIndexOutOfBoundsException e) {
                System.out.println("Invalid section. Must be A, B, C, or D.");
            }
        }

        while (true) {
            try {
                System.out.print("Medical Certificate Issue Year: ");
                int certYear = numScanner.nextInt();
                System.out.print("Doctor Last Name: ");
                String doctor = stringScanner.nextLine();
                temp.setMedicalCertificate(certYear, doctor);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        studentsList.add(temp);
        System.out.println("Student successfully registered!");
    }

    private static void insertTeacher() {
        System.out.println("\n--- INSERT TEACHER ---");
        String name, surname, subject;
        int birthYear;

        while (true) {
            System.out.print("First Name: ");
            name = stringScanner.nextLine();
            if (name.trim().length() >= 2) {
                break;
            }
            System.out.println("Name must be at least 2 characters.");
        }

        while (true) {
            System.out.print("Last Name: ");
            surname = stringScanner.nextLine();
            if (surname.trim().length() >= 2) {
                break;
            }
            System.out.println("Surname must be at least 2 characters.");
        }

        System.out.print("Birth Year (1965-1995): ");
        birthYear = numScanner.nextInt();

        Teacher temp;
        try {
            temp = new Teacher(name, surname, birthYear, "ITALIAN");
        } catch (IllegalArgumentException e) {
            System.out.println("Hiring rejected: " + e.getMessage());
            return;
        }

        while (true) {
            try {
                System.out.print("Subject: ");
                subject = stringScanner.nextLine();
                temp.setSubject(subject);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        teachersList.add(temp);
        System.out.println("Teacher successfully registered!");
    }

    private static void insertMember() {
        System.out.println("\n--- INSERT CLUB MEMBER ---");
        String name, surname;

        while (true) {
            System.out.print("First Name: ");
            name = stringScanner.nextLine();
            if (name.trim().length() >= 2) {
                break;
            }
            System.out.println("Name must be at least 2 characters.");
        }

        while (true) {
            System.out.print("Last Name: ");
            surname = stringScanner.nextLine();
            if (surname.trim().length() >= 2) {
                break;
            }
            System.out.println("Surname must be at least 2 characters.");
        }

        AssociateClub member = new AssociateClub(name, surname);

        while (true) {
            try {
                System.out.print("Medical Certificate Issue Year: ");
                int certYear = numScanner.nextInt();
                System.out.print("Doctor Last Name: ");
                String doctor = stringScanner.nextLine();
                member.setMedicalCertificate(certYear, doctor);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        membersList.add(member);
        System.out.println("Club member successfully registered!");
    }

    private static void printStudents() {
        if (studentsList.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        System.out.println("\n--- STUDENTS REGISTER ---");
        for (Student s : studentsList) {
            System.out.println(s);
        }
    }

    private static void printTeachers() {
        if (teachersList.isEmpty()) {
            System.out.println("No teachers registered.");
            return;
        }
        System.out.println("\n--- TEACHERS REGISTER ---");
        for (Teacher t : teachersList) {
            System.out.println(t);
        }
    }

    private static void printMembers() {
        if (membersList.isEmpty()) {
            System.out.println("No club members registered.");
            return;
        }
        System.out.println("\n--- CLUB MEMBERS REGISTER ---");
        for (AssociateClub m : membersList) {
            System.out.println(m);
        }
    }
}