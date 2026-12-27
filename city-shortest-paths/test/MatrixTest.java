import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MatrixTest {

    @Test
    void testConstructScale() {
        Matrix m = new Matrix(2);
        assertEquals(m.toString(), "[INF,\tINF]\n[INF,\tINF]\n");
        m.addRowAndColumn();
        assertEquals(m.toString(), "[INF,\tINF,\tINF]\n[INF,\tINF,\tINF]\n[INF,\tINF,\tINF]\n");

    }

    @Test
    void testSetGet() {
        Matrix m = new Matrix(2);
        m.setData(1, 2, 3f);
        m.setData(2, 1, 2f);
        assertEquals(m.toString(), "[INF,\t3.0]\n[2.0,\tINF]\n");
        m.addRowAndColumn();
        assertEquals(m.toString(), "[INF,\t3.0,\tINF]\n[2.0,\tINF,\tINF]\n[INF,\tINF,\tINF]\n");
        assertEquals(m.get(2,1), 2f);
    }

    @Test
    void testMaxArray() {
        Matrix m = new Matrix(2);
        m.setData(1, 2, 3f);
        m.setData(2, 1, 2f);
        m.setData(1, 1, 1f);
        assertEquals(m.LowestIndex(), 1);
    }

}