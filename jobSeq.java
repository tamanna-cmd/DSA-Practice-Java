import java.util.*;
public class jobSeq {

    static class job{
        int deadline;
        int profit;
        int id;

        public job(int i, int d, int p){
            deadline = d;
            profit = p;
            id = i;
        }
    }
    
    public static void main(String[] args) {
        int[][] jobInfo = {{4,20},{1,10},{1,40},{1,30}};

        // class k upr array bna liya
        job[] jobs = new job[jobInfo.length];

        for (int i = 0; i < jobs.length; i++) {
            jobs[i] = new job( i, jobInfo[i][0], jobInfo[i][1]);
        }

        // object ko sort krna
        Arrays.sort(jobs, (a,b) -> b.profit - a.profit);

        int time=0;
        ArrayList<job> seq = new ArrayList<>();

        for (int i = 0; i < jobs.length; i++) {
            job curr = jobs[i];

            if(curr.deadline > time){
                seq.add(curr);
                time++;
            }
        }

        //print
        System.out.println("max size = "+ seq.size());
        for (int i = 0; i < seq.size(); i++) {
            System.out.println(seq.get(i).id + " " + seq.get(i).deadline + " " + seq.get(i).profit);
        }
        System.out.println();

    }
}
