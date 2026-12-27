public class Benchmark {

    public static void main(String[] args){
        SortAlg sortAlg = new HeapSort();
        measure(sortAlg);
    }
    public static void measure (SortAlg sortAlg) {
        for (int n=10; n<3001; n=n+100){
            long total = 0;
            long total_sorted = 0;
            for (int i=0; i<100; i++) {
                DataFiles.write();
                Integer[] data = DataFiles.read(n);
                long t = System.nanoTime();
                sortAlg.sort(data);
                total += System.nanoTime() - t;
                t = System.nanoTime();
                sortAlg.sort(data);
                total_sorted += System.nanoTime() - t;
            }

            System.out.print(total/100);
            System.out.print("\t");
            System.out.print(total_sorted/100);
            System.out.print("\n");
        }
    }
}
