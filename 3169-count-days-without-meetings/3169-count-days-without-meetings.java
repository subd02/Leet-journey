class Solution {
    public int countDays(int days, int[][] meetings) {
        Arrays.sort(meetings, Comparator.comparingInt(a -> a[0]));
        int count=0;
        int latestEnd=0;
        for(int i=0; i<meetings.length; i++){
            int start= meetings[i][0];
            int end= meetings[i][1];

            if(start>latestEnd+1){
                count+=start-latestEnd-1;
            }
            latestEnd= Math.max(latestEnd, meetings[i][1]);
        }
        if(latestEnd<days){
            count+= days-latestEnd;
        }
        return count;
    }
}