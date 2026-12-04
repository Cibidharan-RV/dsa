class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        if (left == right) return left;
        if (left < Integer.highestOneBit(right)) return 0;
        return (
            (left & right) 
            & 
            (-1 << 32 - Integer.numberOfLeadingZeros(right - left))
        );
    }
}