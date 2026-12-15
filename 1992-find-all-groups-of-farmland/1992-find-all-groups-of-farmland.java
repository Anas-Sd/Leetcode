class Solution {
    public int[][] findFarmland(int[][] a) {
        int n = a.length;
        int m = a[0].length;

        if(n == 1 && m==1 &&  a[0][0] == 0)
        return new int[0][];

        boolean visited[][] = new boolean[n][m];

        List<int[]> l = new ArrayList<>();

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(a[i][j] == 1 && !visited[i][j])
                {
                    
                    int maxJ = j;
                    visited[i][j] = true;

                    while(++maxJ < m && a[i][maxJ] == 1)
                    {
                        visited[i][maxJ] = true;
                    }

                    int maxI = i;

                    while(++maxI < n && a[maxI][j] == 1)
                    {
                        visited[maxI][j] = true;
                    }

                    l.add(new int[]{i,j,--maxI, --maxJ});

                    for(int x = i; x <= maxI; x++)
                    {
                        for(int y = j; y <= maxJ; y++)
                        {
                            visited[x][y] = true;
                        }
                    }
                }
            }
        }



        return l.toArray(new int[l.size()][]);
    }
}