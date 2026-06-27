import java.util.*;
public class maxLen {
    
    public static void main(String[] args) {
        int[][] input = {{5,24},{39,60},{5,28},{27,40},{50,90}};

        int[][] pairs = new int[input.length][3];
        for (int i = 0; i < pairs.length; i++) {
            pairs[i][0] = i;
            pairs[i][1] = input[i][0];
            pairs[i][2] = input[i][1];
        }

        Arrays.sort(pairs, Comparator.comparingInt(o -> o[2]));
        ArrayList<Integer> ans = new ArrayList<>();

        ans.add(pairs[0][0]);
        int maxL = 1;
        int lastEnd = pairs[0][2];

        for (int i = 1; i < pairs.length; i++) {
            if(pairs[i][1] >= lastEnd){
                maxL++;
                ans.add(pairs[i][0]);
                lastEnd = pairs[i][2];
            }
        }

        for (int i = 0; i < ans.size(); i++) {
            int idx = ans.get(i);
            System.err.println(ans.get(i));
            System.out.println("{" + input[idx][0] + "," + input[idx][1] + "}");
        }

        
    }
}
