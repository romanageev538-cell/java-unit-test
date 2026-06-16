@RunWith(Parameterized.class) // Напиши аннотацию для параметризованных тестов
public class CheckIsAdultTest {

    private final int age;
    private final boolean expectedResult;

    public CheckIsAdultTest(int age, boolean expectedResult) {
        this.age = age;
        this.expectedResult = expectedResult;
    }

    @Parameterized.Parameters
    public static Object[][]getTestData() {
        return new Object[][]{
                {21, true},
                {18, true},
                {15, false},
                {0, false},
                
        };
    }

    @Test
    public void checkIsAdultWhenAgeThenResult() {
        Program program = new Program();
        boolean isAdult = program.checkIsAdult(age);

        String errorMessage = "Для возраста " + age + " ожидался результат " + expectedResult +
                ", но получено: " + isAdult;

        assertEquals(errorMessage, expectedResult, isAdult);
    }
}
