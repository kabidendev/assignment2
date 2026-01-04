package models;

public class Person implements Payable, Comparable<Person> {
    private static int nextId = 1;

    private final int id;
    private String name;
    private String surname;

    public Person(){
        this("", "");
    }

    public Person(String name, String surname){
        this.id = nextId++;
        setName(name);
        setSurname(surname);
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name) {
        this.name = name == null ? "" : name.trim();
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname == null ? "" : surname.trim();
    }

    public String getPosition() {
        return "Student";
    }

    public String getFullName() {
        String full = (name + " " + surname).trim();
        return full.isEmpty() ? "Unknown" : full;
    }

    @Override
    public double getPaymentAmount() {
        return 0.0;
    }

    @Override
    public int compareTo(Person other) {
        if (other == null) {
            return 1;
        }

        int byMoney = Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
        if (byMoney != 0) {
            return byMoney;
        }

        int bySurname = this.getSurname().compareToIgnoreCase(other.getSurname());
        if (bySurname != 0) {
            return bySurname;
        }

        int byName = this.getName().compareToIgnoreCase(other.getName());
        if (byName != 0) {
            return byName;
        }

        return Integer.compare(this.getId(), other.getId());
    }

    @Override
    public String toString() {
        return id + ". " + getFullName();
    }
}
