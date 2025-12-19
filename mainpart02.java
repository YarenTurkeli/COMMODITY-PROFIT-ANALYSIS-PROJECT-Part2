public class mainpart02 {
    public static String mostProfitableCommodityInMonth(int month) {
        if (month < 0 || month > 11)
            return "INVALID_MONTH";

        int max = Integer.MIN_VALUE;
        int index = -1;

        for (int c = 0; c < 5; c++) {
            int sum = 0;
            for (int d = 0; d < 28; d++)
                sum += profits[month][d][c];

            if (sum > max) {
                max = sum;
                index = c;
            }
        }
        return commodities[index] + " " + max;
    }
    public static int totalProfitOnDay(int month, int day) {
        if (month < 0 || month > 11 || day < 1 || day > 28)
            return -9999;

        int total = 0;
        for (int c = 0; c < 5; c++)
            total += profits[month][day - 1][c];
        return total;
    }
}
