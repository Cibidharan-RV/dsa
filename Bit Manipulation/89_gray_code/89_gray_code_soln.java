class Solution {
    public List<Integer> grayCode(int n) {
        int k = (int)Math.pow(2,n);
        int i=0;
        ArrayList<Integer> list = new ArrayList<>();
        int num = 0;

        while (i < k) {
            list.add(num);
            num ^= 1;
            list.add(num);
            num ^= ((num & -num) << 1);
            i+=2;
        }
        return list;
    }
}