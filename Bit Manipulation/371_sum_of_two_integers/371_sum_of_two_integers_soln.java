class Solution {
	public int getSum(int a, int b) {
		int n = 0;
		int carry = 0;

		for (int i = 0; i < 32; i++) {
			int aa = (a >>> i) & 1;
			int bb = (b >>> i) & 1;

			int sum = aa ^ bb ^ carry;
			carry = (aa & bb) | (carry & (aa ^ bb));

			n |= sum << i;
		}

		return n;
	}
}