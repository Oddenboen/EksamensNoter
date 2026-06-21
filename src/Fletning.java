import java.util.ArrayList;

public class Fletning {

    public int[] fletning(int[] arr1, int[] arr2) {
        int[] returArr = new int[arr1.length + arr2.length];
        int indexFirst = 0;
        int indexSecond = 0;

        while (indexFirst < arr1.length && indexSecond < arr2.length) {
            if (arr1[indexFirst] > arr2[indexSecond]) {
                returArr[indexFirst + indexSecond] = arr2[indexSecond];
                indexSecond++;
            } else {
                returArr[indexFirst + indexSecond] = arr1[indexFirst];
                indexFirst++;
            }
        }

        while (indexFirst < arr1.length) {
            returArr[indexFirst + indexSecond] = arr1[indexFirst];
            indexFirst++;
        }

        while (indexSecond < arr2.length) {
            returArr[indexFirst + indexSecond] = arr2[indexSecond];
            indexSecond++;
        }

        return returArr;
    }

    public ArrayList<Integer> fletning(ArrayList<Integer> arr1, ArrayList<Integer> arr2) {
        ArrayList<Integer> returList = new ArrayList<>();
        int indexFirst = 0;
        int indexSecond = 0;

        while (indexFirst < arr1.size() && indexSecond < arr2.size()) {
            if (arr1.get(indexFirst) < arr2.get(indexSecond)) {
                returList.add(arr1.get(indexFirst));
                indexFirst++;
            } else {
                returList.add(arr2.get(indexSecond));
                indexSecond++;
            }
        }

        while (indexFirst < arr1.size()) {
            returList.add(arr1.get(indexFirst));
            indexFirst++;
        }

        while (indexSecond < arr2.size()) {
            returList.add(arr2.get(indexSecond));
            indexSecond++;
        }

        return returList;
    }
}
