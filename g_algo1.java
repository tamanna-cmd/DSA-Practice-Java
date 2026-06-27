import java.util.*;

public class g_algo1 {
    public static void main(String[] args) {
        int[] start = { 1, 3, 0, 5, 8, 5 };
        int[] end = { 6, 2, 4, 7, 9, 9 };

        Double[][] arr = new Double[end.length][3];

        for (int i = 0; i < end.length; i++) {
            arr[i][0] = (double) i;
            arr[i][1] = (double) start[i];
            arr[i][2] = (double) end[i];

        }

        Arrays.sort(arr, Comparator.comparingDouble(o -> o[2]));

        ArrayList<Integer> ans = new ArrayList<>();

        int maxAct = 1;
        ans.add(arr[0][0].intValue());
        Double lastEnd = arr[0][2];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i][1] >= lastEnd) {
                maxAct++;
                ans.add(arr[i][0].intValue());
                lastEnd = arr[i][2];
            }
        }

        for (int i = 0; i < ans.size(); i++) {
            System.out.println(ans.get(i) + " ");
        }

    }
}
