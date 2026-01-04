package models;

public class Student extends Person {
    public static final double STIPEND = 52000.00;
    private static final double MIN_GPA_FOR_STIPEND = 2.67;

    private double gpa;

    public Student() {
        this("", "", 0.0);
    }

    public Student(String name, String surname, double gpa) {
        super(name, surname);
        setGpa(gpa);
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (Double.isNaN(gpa) || gpa < 0) {
            this.gpa = 0.0;
            return;
        }
        if (gpa > 4.0) {
            this.gpa = 4.0;
            return;
        }
        this.gpa = gpa;
    }

    public boolean receivesStipend() {
        return gpa > MIN_GPA_FOR_STIPEND;
    }

    @Override
    public double getPaymentAmount() {
        return receivesStipend() ? STIPEND : 0.0;
    }

    @Override
    public int compareTo(Person other) {
        return super.compareTo(other);
    }

    @Override
    public String toString() {
        return "Student: " + super.toString();
    }
}
