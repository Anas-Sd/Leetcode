class Solution {
    public int findCenter(int[][] a) {
        int one = a[0][0];
        int two = a[0][1];

        for(int i=1;i<a.length;i++)
        {
            int first = a[i][0];
            int second = a[i][1];

            if(one == first)
            return one;
            else if(one == second)
            return one;
            else
            return two;
        }
        return -10;
    }
}