package test;

import main.ParseFromData;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Map;

public class ParseFromDataTest {

    @Test
    public void testParseFormData() {
        String formData = "firstname=Ivan&lastname=Petrov&email=ivan%40gmail.com";

        Map<String, String> result = ParseFromData.parseFormData(formData);

        assertEquals("Ivan", result.get("firstname"));
        assertEquals("Petrov", result.get("lastname"));
        assertEquals("ivan@gmail.com", result.get("email"));
    }
}
