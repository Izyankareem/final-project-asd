public class Sort {
    public static void mergeSortBySold(Menu[] input, boolean ascending) {
        if (input.length <= 1)
            return;

        int mid = input.length / 2;
        Menu[] left = copyRange(input, 0, mid);
        Menu[] right = copyRange(input, mid, input.length);

        mergeSortBySold(left, ascending);
        mergeSortBySold(right, ascending);
        mergeBySold(left, right, input, ascending);
    }

    private static void mergeBySold(Menu[] left, Menu[] right, Menu[] input, boolean ascending) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            boolean takeLeft = ascending
                    ? left[i].sold <= right[j].sold
                    : left[i].sold >= right[j].sold;

            if (takeLeft)
                input[k++] = left[i++];
            else
                input[k++] = right[j++];
        }

        while (i < left.length)
            input[k++] = left[i++];
        while (j < right.length)
            input[k++] = right[j++];
    }

    public static void mergeSortByName(Menu[] input) {
        if (input.length <= 1)
            return;

        int mid = input.length / 2;
        Menu[] left = copyRange(input, 0, mid);
        Menu[] right = copyRange(input, mid, input.length);

        mergeSortByName(left);
        mergeSortByName(right);
        mergeByName(left, right, input);
    }

    private static void mergeByName(Menu[] left, Menu[] right, Menu[] input) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i].name.compareToIgnoreCase(right[j].name) <= 0)
                input[k++] = left[i++];
            else
                input[k++] = right[j++];
        }

        while (i < left.length)
            input[k++] = left[i++];
        while (j < right.length)
            input[k++] = right[j++];
    }

    private static Menu[] copyRange(Menu[] source, int start, int end) {
        Menu[] result = new Menu[end - start];
        for (int i = start; i < end; i++) {
            result[i - start] = source[i];
        }
        return result;
    }

}
