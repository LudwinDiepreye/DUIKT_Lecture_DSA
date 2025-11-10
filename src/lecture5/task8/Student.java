package lecture5.task8;

class Student {
    private String name;
    private int age;
    private double averageGrade;
    private String group;

    public Student(String name, int age, double averageGrade, String group) {
        this.name = name;
        this.age = age;
        this.averageGrade = averageGrade;
        this.group = group;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public double getAverageGrade() { return averageGrade; }
    public String getGroup() { return group; }

    @Override
    public String toString() {
        return String.format("%s (Age: %d, Grade: %.2f, Group: %s)",
                name, age, averageGrade, group);
    }
}