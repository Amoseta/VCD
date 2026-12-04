package lt.vcd;
import java.util.Arrays;

class Student {
    private String name;
    private int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return name + " (" + grade + ")";
    }
}

public class Main {
    static void main(String[] args) {
        Student[] students = {
                new Student("Renata", 99),
                new Student("Zenonas", 95),
                new Student("Ieva", 71),
                new Student("Tomas", 88)
        };

        // Rūšiavimas pagal vardą (nuo A iki Z)
        Arrays.sort(students, (s1, s2) -> s1.getName().compareTo(s2.getName()));
        System.out.println("By name: " + Arrays.toString(students));

        // Rūšiavimas pagal pažymį (nuo didžiausio iki mažiausio)
        Arrays.sort(students, (s1, s2) -> Integer.compare(s2.getGrade(), s1.getGrade()));
        System.out.println("By grade: " + Arrays.toString(students));
    }
}
