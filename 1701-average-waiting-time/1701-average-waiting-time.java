class Solution {
    public double averageWaitingTime(int[][] a) 
    {
        int n = a.length;
        int m = a[0].length;
        double avg = 0;
        int timeTaking = 0;
        long waitingTime = 0;

        for(int i=0;i<n;i++)
        {
            int arrival = a[i][0];
            int time = a[i][1];

            timeTaking = Math.max(arrival + time, timeTaking + time);
            waitingTime += (timeTaking - arrival);
        }

        return (double)waitingTime / n;
    }
}