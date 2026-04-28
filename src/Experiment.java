import java.util.Arrays;

public class Experiment {

    private Sorter sorter;
    private Searcher searcher;


    public Experiment() {
        sorter = new Sorter();
        searcher = new Searcher();
    }

    // MEASURE SORT TIME
    public long measureSortTime(int[] arr, String type) {

        int[] copy = Arrays.copyOf(arr, arr.length);

        long start = System.nanoTime();

        if (type.equals("basic")) {
            sorter.basicSort(copy);
        } else if (type.equals("advanced")) {
            sorter.advancedSort(copy);
        }

        long end = System.nanoTime();
        return end - start;
    }

    // MEASURE SEARCH TIME
    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();
        searcher.search(arr, target);
        long end = System.nanoTime();
        return end - start;
    }

    // RUN EXPERIMENTS
    public void runAllExperiments() {

        System.out.println("===========================================");
        System.out.println("       ALGORITHM PERFORMANCE RESULTS       ");
        System.out.println("===========================================\n");


        int[] small  = sorter.generateRandomArray(10);
        int[] medium = sorter.generateRandomArray(100);
        int[] large  = sorter.generateRandomArray(1000);


        int[] smallSorted  = new int[10];
        int[] mediumSorted = new int[100];
        int[] largeSorted  = new int[1000];
        for (int i = 0; i < 10;   i++) smallSorted[i]  = i;
        for (int i = 0; i < 100;  i++) mediumSorted[i] = i;
        for (int i = 0; i < 1000; i++) largeSorted[i]  = i;

        // BUBBLE SORT
        System.out.println("---------- BUBBLE SORT (Basic) ----------");
        System.out.println("Random  - Small  (10):   " + measureSortTime(small,        "basic") + " ns");
        System.out.println("Random  - Medium (100):  " + measureSortTime(medium,       "basic") + " ns");
        System.out.println("Random  - Large  (1000): " + measureSortTime(large,        "basic") + " ns");
        System.out.println("Sorted  - Small  (10):   " + measureSortTime(smallSorted,  "basic") + " ns");
        System.out.println("Sorted  - Medium (100):  " + measureSortTime(mediumSorted, "basic") + " ns");
        System.out.println("Sorted  - Large  (1000): " + measureSortTime(largeSorted,  "basic") + " ns");

        // QUICK SORT
        System.out.println("\n---------- QUICK SORT (Advanced) ----------");
        System.out.println("Random  - Small  (10):   " + measureSortTime(small,        "advanced") + " ns");
        System.out.println("Random  - Medium (100):  " + measureSortTime(medium,       "advanced") + " ns");
        System.out.println("Random  - Large  (1000): " + measureSortTime(large,        "advanced") + " ns");
        System.out.println("Sorted  - Small  (10):   " + measureSortTime(smallSorted,  "advanced") + " ns");
        System.out.println("Sorted  - Medium (100):  " + measureSortTime(mediumSorted, "advanced") + " ns");
        System.out.println("Sorted  - Large  (1000): " + measureSortTime(largeSorted,  "advanced") + " ns");

        // BINARY SEARCH
        System.out.println("\n---------- BINARY SEARCH ----------");
        System.out.println("Sorted  - Small  (10):   " + measureSearchTime(smallSorted,  5)   + " ns");
        System.out.println("Sorted  - Medium (100):  " + measureSearchTime(mediumSorted, 50)  + " ns");
        System.out.println("Sorted  - Large  (1000): " + measureSearchTime(largeSorted,  500) + " ns");

        System.out.println("\n===========================================");
        System.out.println("              EXPERIMENTS DONE             ");
        System.out.println("===========================================");
    }
}