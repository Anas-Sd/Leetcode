class Solution {
    public int countServers(int[][] a) {
        int n = a.length;
        int m = a[0].length;
        int count = 0;

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                boolean server = false;
                if(a[i][j] == 1)
                {
                    for(int row=0;row<m;row++)
                    {
                        if(row != j && a[i][row] == 1)
                        {
                            count++;
                            server = true;
                            break;
                        }
                    }

                    if(!server)
                    {
                        for(int col=0;col<n;col++)
                        {
                            if(col != i && a[col][j] == 1)
                            {
                                count++;
                                break;
                            }
                        }
                    }
                }
            }
        }
            return count;
    }
}