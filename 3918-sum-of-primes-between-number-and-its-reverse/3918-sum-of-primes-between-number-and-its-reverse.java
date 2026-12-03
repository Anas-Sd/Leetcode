class Solution {
    public int sumOfPrimesInRange(int n) {
        int rev = 0;
        int org = n;
        while(n > 0)
        {
            rev = rev * 10 + (n%10);
            n /= 10;
        }
        int sum = 0;
        for(int i=Math.min(org, rev);i<=Math.max(org,rev);i++)
        {
            if(prime(i))
            sum += i;
        }

        return sum;
    }

    static boolean prime(int n)
    {
        if(n <= 1)
        return false;

        for(int i=2;i<n;i++)
        if(n % i == 0)
        return false;

        return true;
    }
}