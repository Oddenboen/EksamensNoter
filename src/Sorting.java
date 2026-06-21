public class Sorting {

    public Sorting() {
    }


    public void bubbleSort(int[] listen) {
        for (int i = 0; i < listen.length; i++) {
            for (int j = 0; j < listen.length - i - 1; j++) {
                if (listen[j] > (listen[j + 1])) {
                    int temp = listen[j];
                    listen[j] = listen[j + 1];
                    listen[j + 1] = temp;
                }
            }
        }
    }

    public void selectionSort(int[] listen) {
        for (int i = 0; i < listen.length; i++) {
            int lowest = listen[i];
            int lowestIndex = i;
            for (int j = i; j < listen.length; j++) {
                if (lowest > listen[j]) {
                    lowest = listen[j];
                    lowestIndex = j;
                }
            }
            int temp = listen[i];
            listen[i] = lowest;
            listen[lowestIndex] = temp;
        }
    }

    public void insertionSort(int[] listen) {
        for (int i = 1; i < listen.length; i++) {
            int next = listen[i];
            boolean found = false;
            int j = i;
            while (!found && j > 0) {
                if (next >= listen[j-1]) {
                    found = true;
                } else {
                    listen[j] = listen[j-1];
                    j--;
                }
            }
            listen[j] = next;
        }
    }
}
