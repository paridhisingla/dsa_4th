class Solution {
    public int bulbSwitch(int n) {
        long k = (long) Math.sqrt(n);
        while (k * k > n) k--;
        while ((k + 1) * (k + 1) <= n) k++;
        return (int) k;
    }
}