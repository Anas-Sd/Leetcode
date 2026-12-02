class Solution {
    public String removeOccurrences(String s, String part) {
        StringBuilder sb = new StringBuilder(s);
        int partLength = part.length();
        int n = sb.length();
        
        for(int i=0;;)
        {
            if(i + partLength <= sb.length() && sb.substring(i, i+partLength).equals(part))
            {
                sb.delete(i, i+partLength);
                i = (i - partLength >= 0 ? i - partLength : 0);
            }
            else
            i++;
            System.out.println(sb.toString());

            if(!sb.toString().contains(part))
            break;
        }

        return sb.toString();
    }
}