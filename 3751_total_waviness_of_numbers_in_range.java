class Solution {
    public int totalWaviness(int num1, int num2) {
        int total = 0;

        for (int i = num1; i <= num2; i++) {
            total += waviness(i);
        }

        return total;
    }

    private int waviness(int num) {
        String s = Integer.toString(num);

        if (s.length() < 3) {
            return 0;
        }

        int count = 0;
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length - 1; i++) {
            if ((arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) ||
                (arr[i] < arr[i - 1] && arr[i] < arr[i + 1])) {
                count++;
            }
        }

        return count;
    }
}
