import java.util.*;;

public class fract {
    public static void main(String[] args) {
        int[] wts = { 10, 20, 30 };
        int[] value = { 60, 100, 120 };
        int w = 50;

        Double[][] ratio = new Double[value.length][2];

        for (int i = 0; i < value.length; i++) {
            ratio[i][0] = (double) i;
            ratio[i][1] = value[i] / (double) wts[i];
        }

        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        int capacity = w;
        int maxValue = 0;

        for (int i = ratio.length-1; i>=0; i--) {
            int idx = ratio[i][0].intValue();
            
                if (capacity >= wts[idx]) {
                    maxValue += value[idx];
                    capacity -= wts[idx];
                } else {
                    maxValue += capacity*ratio[i][1];
                    capacity = 0;
                }
            
        }

        System.out.println(maxValue);
    }
}


// Sort by ratio descending
        // Arrays.sort(ratio, (a, b) -> Double.compare(b[1], a[1]));