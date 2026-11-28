class Solution {
    public int[] minOperations(String boxes) {
        int n=boxes.length();
        int a[] = new int[boxes.length()];
        int steps = 0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i != j)
                {
                    if(boxes.charAt(j) == '1')
                    {
                        steps += Math.abs(j - i);
                    }
                }
            }
            a[i] = steps;
            steps = 0;
        }

        return a;
    }
}