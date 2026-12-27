import static org.junit.jupiter.api.Assertions.*;
import org.junit.Test;

/**
 * Unit test: HeapSort.
 *
 * @author Manuel Martinez
 * @author Pablo Herrera
 * @author Jorge Andrino
 */

public class HeapSortTest {

    @Test
    public void testSortNum() {
        Integer[] data = DataFiles.read(1000);
        SortAlg sortAlg = new HeapSort();
        sortAlg.sort(data);

        for (int i=0; i<999; i++){
            if (data[i] > data[i+1]){
                fail("Error");
            }
        }
    }

    @Test
    public void testSortString() {
        String[] data = {"abc", "aab", "bac", "bab"};
        SortAlg sortAlg = new HeapSort();
        sortAlg.sortComp(data);
        String[] ref = {"aab", "abc", "bab", "bac"};

        for (int i=0; i<4; i++){
            assertEquals(data[i], ref[i], "Error");
        }

    }
}
