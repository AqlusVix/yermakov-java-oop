package student;

import generics.ComparableEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student implements ComparableEntity<Student> {
    private String name;
    private List<Integer> grades;
    private final GradeRule gradeRule;

    public Student(String name, int... grades) {
        this(name, null, grades);
    }

    public Student(String name, GradeRule gradeRule, int... grades) {
        this.name = name;
        this.gradeRule = gradeRule;
        this.grades = new ArrayList<>();
        for (int grade : grades) {
            addGrade(grade);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Integer> getGrades() {
        return List.copyOf(grades);
    }

    public void setGrades(List<Integer> grades) {
        List<Integer> checked = new ArrayList<>();
        for (Integer grade : grades) {
            checkGrade(grade);
            checked.add(grade);
        }
        this.grades = checked;
    }

    public void addGrade(int grade) {
        checkGrade(grade);
        grades.add(grade);
    }

    public void setGrade(int index, int grade) {
        checkGrade(grade);
        grades.set(index, grade);
    }

    private void checkGrade(Integer grade) {
        if (grade == null || (gradeRule != null && !gradeRule.isValid(grade))) {
            throw new InvalidGradeException(name);
        }
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0;
        }
        int total = 0;
        for (int grade : grades) {
            total += grade;
        }
        return (double) total / grades.size();
    }

    public boolean isExcellentStudent() {
        if (grades.isEmpty()) {
            return false;
        }
        for (int grade : grades) {
            if (grade != 5) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Student student)) return false;
        return Objects.equals(name, student.name)
                && Double.compare(getAverageGrade(), student.getAverageGrade()) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, getAverageGrade());
    }

    @Override
    public int compare(Student other) {
        return Double.compare(getAverageGrade(), other.getAverageGrade());
    }

    @Override
    public String toString() {
        return name + ": " + grades;
    }
}
