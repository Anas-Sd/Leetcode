class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<n;i++)
        {
            if(i % 2 != 0)
            {
                int digit = s.charAt(i) - '0';
                char value = shift(s.charAt(i-1) , digit);
                sb.append(value);
            }
            else
            sb.append(s.charAt(i));
        }

        return sb.toString();
    }

    static char shift(char c, int d)
    {
        int digit = c;
        char result = (char) (digit + d);
        return result;
    }
}