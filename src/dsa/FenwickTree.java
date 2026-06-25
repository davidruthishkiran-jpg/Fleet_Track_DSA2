package dsa;

public class FenwickTree {

    int[] BIT = new int[100];

    public void update(int index, int value) {
        while (index < 100) {
            BIT[index] += value;
            index += index & (-index);
        }
    }

    public int query(int index) {
        int sum = 0;
        while (index > 0) {
            sum   += BIT[index];
            index -= index & (-index);
        }
        return sum;
    }
}
