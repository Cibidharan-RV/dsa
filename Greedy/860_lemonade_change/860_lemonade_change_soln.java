class Solution {
    public int fives, tens;
    public boolean lemonadeChange(int[] bills) {
        fives = 0;
        tens = 0;
        for (int b : bills) {
            if (b == 5) fives++;
            else if (b == 10) {
                if (fives > 0) {
                    tens++;
                    fives--;
                }
                else return false;
            } else if (b == 20) {
                if (tens > 0 && fives > 0) {
                    tens--;
                    fives--;
                } else if (fives >= 3) {
                    fives -= 3;
                }
                else return false;
            }
        }
        return true;
    }
}