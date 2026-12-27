/**
 * @author Pablo Herrera
 * @since 19/05/2022
 */

import java.util.ArrayList;

/**
 * Adjacency matrix used to implement the graph
 */
public class Matrix {

    private ArrayList<ArrayList<Float>> data;
    final float Infinity = Float.POSITIVE_INFINITY;
    final float NegativeInfinity = Float.NEGATIVE_INFINITY;
    private int size = 0;

    /**
     * Creates an empty matrix
     */
    Matrix(){
        data = new ArrayList<ArrayList<Float>>();
    }

    /**
     * Creates a matrix of the given size
     * @param size dimension
     */
    Matrix(int size){
        this(size, false);
    }

    /**
     * Creates a matrix of the given size, filled with zeros or infinity
     * @param size size of the matrix
     * @param zero whether to fill it with zeros
     */
    Matrix(int size, boolean zero) {
        this();
        for (int i = 0; i < size; i++) {
            ArrayList<Float> arr = new ArrayList<Float>();
            for (int j = 0; j < size; j++) {
                if (zero) {
                    arr.add(0f);
                }
                else {
                    arr.add(Infinity);
                }
            }
            data.add(arr);
        }
        this.size = size;
    }

    /**
     * Adds one row and one column to the matrix
     */
    public void addRowAndColumn() {
        size = size + 1;
        for (ArrayList<Float> arr : data) {
            arr.add(Infinity);
        }
        ArrayList<Float> array = new ArrayList<Float>();
        for (int i = 0; i < size; i++) {
            array.add(Infinity);
        }
        data.add(array);
    }

    /**
     * Sets a value of the matrix
     * @param i row
     * @param j column
     * @param e value
     */
    public void setData(int i, int j, float e) {
        i--;
        j--;
        ArrayList<Float> array = data.get(i);
        array.set(j, e);
        data.set(i, array);
    }

    /**
     * Returns the value at a position of the matrix
     * @param i row
     * @param j column
     * @return value at that position
     */
    public Float get(int i, int j) {
        i--;
        j--;
        return data.get(i).get(j);
    }

    /**
     * Returns the maximum value of each column
     * @return list of maximum values
     */
    private ArrayList<Float> MaxArray() {
        ArrayList<Float> MaxArr = new ArrayList<Float>();
        for (int i=0; i<size; i++) {
            float max = NegativeInfinity;
            for (ArrayList<Float> arr : data) {
                if (max < arr.get(i)) {
                    max = arr.get(i);
                }
            }
            MaxArr.add(max);
        }
        return MaxArr;

    }

    /**
     * Returns the index of the lowest maximum
     * @return lowest index
     */
    public int LowestIndex() {
        ArrayList<Float> maxArr = MaxArray();
        float min = Infinity;
        int lowestindex = 0;
        for (int i=0; i<maxArr.size(); i++) {
            if (maxArr.get(i) < min) {
                min = maxArr.get(i);
                lowestindex = i + 1;
            }
        }
        return lowestindex;
    }

    /**
     * Returns a copy of the matrix
     * @return matrix
     */
    public Matrix generateCopy() {
        Matrix matrix = new Matrix(size, false);
        for (int i=1; i<=size; i++) {
            for (int j=1; j<=size; j++) {
                matrix.setData(i,  j, get(i, j));
            }
        }
        return matrix;
    }

    /**
     * Converts the matrix to text
     * @return matrix as text
     */
    @Override
    public String toString() {
        String matrix_string = "";
        for (ArrayList<Float> arr : data) {
            matrix_string += "[";
            for (Float f : arr) {
                if (f == Infinity) {
                    matrix_string += "INF,\t";
                } else {
                    matrix_string += f.toString() + ",\t";
                }
            }
            matrix_string = matrix_string.substring(0, matrix_string.length() - 2);
            matrix_string += "]\n";
        }
        return matrix_string;
    }
}