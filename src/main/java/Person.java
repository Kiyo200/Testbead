public class Person {
    private int id;
    private String name;
    private int age;
    private boolean isStudent;
    private int score;

    public Person(int id, String name, int age, boolean isStudent, int score) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.isStudent = isStudent;
        this.score = score;
    }


    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean isStudent() {
        return isStudent;
    }

    public int getScore() {
        return score;
    }
}