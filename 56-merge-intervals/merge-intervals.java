class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals,(a,b)-> Integer.compare(a[0],b[0]));
        int start = intervals[0][0];
        int end = intervals[0][1];
        List<int[]> result = new ArrayList<>();
        for(int i =1;i<n;i++){
            int nextStart = intervals[i][0];
            int nextEnd = intervals[i][1];
            if(nextStart<=end){
                end = Math.max(end,nextEnd);
            }else{
                result.add(new int[]{start,end});
                start = nextStart;
                end = nextEnd;
            }
        }
        result.add(new int [] {start,end});
        return result.toArray(new int[result.size()][]);
        
    }
}