public class Student {
    private String name;
    private double score;
    private char grade;

    public Student(String name, double score, char grade) {
        this.name = name;
        this.score = score;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public char getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', score=" + score + ", grade=" + grade + "}";
    }
}
