class Solution {
    public boolean doesAliceWin(String s) {
        int n = s.length();
        int count = 0;

        for(int i=0;i<n;i++)
        {
            char c = s.charAt(i);
            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
            count++;
        }

        if(count == 1)
        return true;
        else if(count == 0)
        return false;
        else if(count % 2 != 0)
        return true;
        else
        {
            if(count % 2 == 0)
            return true;
            else
            return false;
        }
    }
}