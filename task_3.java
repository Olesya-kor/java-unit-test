import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class Task3Test {
	
    private final int age;
    private final boolean result;

    public Task3Test(int age, boolean result) {
        this.age = age;
        this.result = result;
    }

    @Parameters
    public static Object[][] getData() {
        return new Object[][] {
            {17, false},
            {18, true},
            {19, true},
            {21, true}
        };
    }

    @Test
    public void checkIsAdultWhenAgeThenResult() {
        Program program = new Program();
        boolean isAdult = program.checkIsAdult(age);
        assertEquals("Ошибка: для возраста " + age + " ожидалось " + result, result, isAdult);
    }
}
