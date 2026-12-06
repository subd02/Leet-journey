class Solution {
    public int secondsBetweenTimes(String startTime, String endTime) {
        String[] start = startTime.split(":");
        String[] end = endTime.split(":");
        int hours= Integer.parseInt(end[0])-Integer.parseInt(start[0]);
        int mins= Integer.parseInt(end[1])-Integer.parseInt(start[1]);
        int secs= Integer.parseInt(end[2])-Integer.parseInt(start[2]);
        return (hours*3600)+(mins*60)+secs;
    }
}