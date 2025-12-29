import ru.netology.stats.StatsService;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        StatsService service = new StatsService();

        long[] sales = {
                8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18
        };
        int sum = service.salesSum(sales);
        System.out.println("Сумма всех продаж: " + sum);

        int avSum = service.averageSum(sales);
        System.out.println("Средняя сумма всех продаж в месяц: " + avSum);

        int maxMonth = service.maxSales(sales);
        System.out.println("Номер месяца с пиком продаж: " + maxMonth);

        int minMonth = service.minSales(sales);
        System.out.println("Номер месяца с минимумом продаж: " + minMonth);

        int count = service.averageSumLess(sales);
        System.out.println("Количество месяцев с продажами ниже среднего: " + count);

        int sumMore = service.averageSumMore(sales);
        System.out.println("Количество месяцев с продажами выше среднего: " + sumMore);
    }
}
