import java.util.List;
import java.util.ArrayList;

public class PersonStatistics {
    private List<Person> people;

    public PersonStatistics(List<Person> people) {
        setPeople(people);
    }

    public void setPeople(List<Person> people) {
        if (people == null) {
            throw new IllegalArgumentException();
        }
        this.people = people;
    }

    public double getAverageAge() {
        if (people.isEmpty()) return 0;
        double sum = 0;
        for (Person p : people) {
            sum += p.getAge();
        }
        return sum / people.size();
    }

    public int getNumberOfStudents() {
        int count = 0;
        for (Person p : people) {
            if (p.isStudent()) {
                count++;
            }
        }
        return count;
    }

    public Person getPersonWithHighestScore() {
        if (people.isEmpty()) return null;
        Person max = people.get(0);
        for (Person p : people) {
            if (p.getScore() > max.getScore()) {
                max = p;
            }
        }
        return max;
    }

    public double getAverageScoreOfStudents() {
        if (people.isEmpty()) return 0;
        double sum = 0;
        int count = 0;
        for (Person p : people) {
            if (p.isStudent()) {
                sum += p.getScore();
                count++;
            }
        }
        if (count == 0) return 0;
        return sum / count;
    }

    public Person getOldestStudent() {
        if (people.isEmpty()) return null;
        Person oldestStudent = null;
        for (Person p : people) {
            if (p.isStudent()) {
                if (oldestStudent == null || p.getAge() > oldestStudent.getAge()) {
                    oldestStudent = p;
                }
            }
        }
        return oldestStudent;
    }

    public boolean isAnyoneFailing() {
        for (Person p : people) {
            if (p.getScore() < 40) {
                return true;
            }
        }
        return false;
    }
}