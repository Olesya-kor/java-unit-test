import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class Task1Test {
    
    @Test
    public void checkIsAdultWhenAgeIsMoreThan18True() {
        Program program = new Program();
        boolean isAdult = program.checkIsAdult(19);
        
        assertEquals("Ошибка: пользователь в возрасте 19 лет должен быть признан совершеннолетним", true, isAdult);
    }
}
