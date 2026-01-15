import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

class PersonStatisticsTest {
    private PersonStatistics stats;
    private List<Person> list1;
    private List<Person> list2;

    @BeforeEach
    void setUp() {
        list1 = new ArrayList<>();
        list1.add(new Person(1, "Adam", 20, true, 80));
        list1.add(new Person(2, "Bela", 30, false, 35));
        list1.add(new Person(3, "Cecil", 25, true, 90));

        list2 = new ArrayList<>();
        list2.add(new Person(4, "Dora", 18, true, 39));
        list2.add(new Person(5, "Elemer", 45, false, 100));

        stats = new PersonStatistics(list1);
    }

    @Test
    void testGetAverageAgeDynamic() {
        assertEquals(25.0, stats.getAverageAge(), 0.001);
        stats.setPeople(list2);
        assertEquals(31.5, stats.getAverageAge(), 0.001);
    }

    @Test
    void testGetNumberOfStudentsChanges() {
        assertEquals(2, stats.getNumberOfStudents());
        stats.setPeople(list2);
        assertEquals(1, stats.getNumberOfStudents());
    }

    @Test
    void testHighestScoreWithTie() {
        list2.add(new Person(6, "Fanni", 20, true, 100));
        stats.setPeople(list2);
        int topScore = stats.getPersonWithHighestScore().getScore();
        assertEquals(100, topScore);
    }

    @Test
    void testIsAnyoneFailingBoundary() {
        List<Person> boundaryList = new ArrayList<>();
        boundaryList.add(new Person(7, "Gabor", 20, true, 40));
        stats.setPeople(boundaryList);
        assertFalse(stats.isAnyoneFailing()); // 40 pont még nem bukás
    }

    @Test
    void testIsAnyoneFailingTrue() {
        assertTrue(stats.isAnyoneFailing()); // Bela 35 pontja miatt
    }

    @Test
    void testAverageScoreOnlyForStudents() {
        assertEquals(85.0, stats.getAverageScoreOfStudents(), 0.001);
    }

    @Test
    void testOldestStudentFilter() {
        assertEquals("Cecil", stats.getOldestStudent().getName());
        stats.setPeople(list2);
        assertEquals("Dora", stats.getOldestStudent().getName()); // Elemer nem tanuló
    }

    @Test
    void testEmptyListAverageAge() {
        stats.setPeople(new ArrayList<>());
        assertEquals(0, stats.getAverageAge()); // Üres lista esetén 0
    }

    @Test
    void testEmptyListNullHighestScore() {
        stats.setPeople(new ArrayList<>());
        assertNull(stats.getPersonWithHighestScore());
    }

    @Test
    void testSetPeopleThrowsExceptionOnNull() {
        assertThrows(IllegalArgumentException.class, () -> stats.setPeople(null)); // Null nem megengedett
    }
}