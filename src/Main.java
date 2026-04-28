public class Main {
    public static void main(String[] args) {


        Sorter sorter = new Sorter();
        Searcher searcher = new Searcher();
        Experiment exp = new Experiment();

        int[] arr = sorter.generateRandomArray(10);

        System.out.println("Before sorting:");
        sorter.printArray(arr);

        sorter.basicSort(arr);
        System.out.println("After Bubble Sort:");
        sorter.printArray(arr);

        exp.runAllExperiments();
    }

}