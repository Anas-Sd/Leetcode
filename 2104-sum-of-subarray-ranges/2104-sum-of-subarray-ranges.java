class Solution {
    public long subArrayRanges(int[] a) {
        int n = a.length;

        long sum = 0;

        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
                int max = a[j];
                int min = a[j];

                for(int k=i;k<=j;k++)
                {
                    max = Math.max(max, a[k]);
                    min = Math.min(min, a[k]);
                    // System.out.println(max + " " + min);
                }

                sum += (max - min);
                // System.out.println("SUM : "+ sum);
            }
        }

        return sum;
    }
}