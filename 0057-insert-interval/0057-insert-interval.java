class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n=intervals.length;
        ArrayList<int[]> gg=new ArrayList<>();
        int i=0;

        while(i<n && intervals[i][1]<newInterval[0]){
            gg.add(intervals[i]);
            i++;
        }

        while(i<n && intervals[i][0]<=newInterval[1]){
            newInterval[0]=Math.min(intervals[i][0],newInterval[0]);
            newInterval[1]=Math.max(intervals[i][1],newInterval[1]);
            i++;
        }

        gg.add(newInterval);

        while(i<n){
            gg.add(intervals[i]);
            i++;
        }

        return gg.toArray(new int[gg.size()][]);
    }
}