/**
 * Unit test: DataFiles.
 *
 * @author Manuel Martinez
 * @author Pablo Herrera
 * @author Jorge Andrino
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.Test;

public class DataFilesTest {

    @Test
    public void test(){
        DataFiles.write();
        Integer[] data = DataFiles.read(2);
        assertEquals(data.length, 2, "Error");

    }
}
