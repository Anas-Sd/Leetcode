class Solution {
    public int minimumBuckets(String s) {
        int n = s.length();

        if(n == 1)
        if(s.charAt(0) == 'H') 
        return -1;
        else
        return 0;

        // for(int i=0;i<n;i++)
        // if((s.charAt(i) == 'H') && ((i-1 >= 0 && s.charAt(i-1) == 'H' && s.charAt(i) == 'H') || (i+1 < n && s.charAt(i) == 'H' && s.charAt(i+1) == 'H')))
        // return -1;


        int i = -1;
        StringBuilder sb = new StringBuilder(s);
        int foodBuckets = 0;
        while(true)
        {
            if(++i >= n)
            break;

            if(sb.charAt(i) == 'H')
            {
                if(i > 0 && sb.charAt(i-1) == 'F')
                continue;

                if(i+1 < n && sb.charAt(i+1) == '.')
                {
                    sb.setCharAt(i+1, 'F');
                    foodBuckets++;
                }
                else if(i-1 >= 0 && sb.charAt(i-1) == '.')
                {
                    sb.setCharAt(i-1, 'F');
                    foodBuckets++;
                }
                else
                return -1;                
            }
        }

        return foodBuckets;
    }
}