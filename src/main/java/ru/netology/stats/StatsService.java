package ru.netology.stats;

public class StatsService {

    public int salesSum(long[] sales) {
        int sum = 0;

        for (long sale : sales) {
            sum += sale;
        }
        return sum;
    }

    public int averageSum(long[] sales) {
        int avSum = 0;
        int sum = 0;

        for (long sale : sales) {
            avSum = (sum += sale) / 12;
        }
        return avSum;
    }

    public int maxSales(long[] sales) {
        int maxMonth = 0; // номер месяца с максимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) { // значит, в рассматриваемом i-м месяце продаж больше
                maxMonth = i; // запомним его как максимальный
            }
        }
        return maxMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int minSales(long[] sales) {
        int minMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) { // значит, в рассматриваемом i-м месяце продаж меньше
                minMonth = i; // запомним его как минимальный
            }
        }

        return minMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int averageSumLess(long[] sales) {

        int averSum = averageSum(sales); // среднее значение продаж в месяц
        int target = averSum;
        int count = 0;

        for (long sale : sales) {
            if (sale < target) {
                count++;
            }
        }

        return count;
    }

    public int averageSumMore(long[] sales) {

        int averSum = averageSum(sales); // среднее значение продаж в месяц
        int target = averSum;
        int sumMore = 0;

        for (long sale : sales) {
            if (sale > target) {
                sumMore++;
            }
        }

        return sumMore;

    }
}