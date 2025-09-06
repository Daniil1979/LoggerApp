import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        logger.log("Запускаем программу");
        logger.log("Просим пользователя ввести входные данные для списка");
        System.out.print("Введите размер списка: ");
        int n = 0;
        while (true) {
            try {
                n = Integer.parseInt(scanner.nextLine());
                if (n < 0) {
                    logger.log("Пользователь ввёл отрицательное число для размера списка");
                    System.out.print("Размер списка не может быть отрицательным. Введите снова: ");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                logger.log("Пользователь ввёл некорректные данные для размера списка");
                System.out.print("Введите целое число: ");
            }
        }

        System.out.print("Введите верхнюю границу для значений: ");
        int m = 0;
        while (true) {
            try {
                m = Integer.parseInt(scanner.nextLine());
                if (m < 0) {
                    logger.log("Пользователь ввёл отрицательное число для верхней границы");
                    System.out.print("Верхняя граница не может быть отрицательной. Введите снова: ");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                logger.log("Пользователь ввёл некорректные данные для верхней границы");
                System.out.print("Введите целое число: ");
            }
        }

        logger.log("Создаём и наполняем список");
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(random.nextInt(m + 1)); // [0, m]
        }

        System.out.print("Вот случайный список: ");
        for (Integer num : list) {
            System.out.print(num + " ");
        }
        System.out.println();

        logger.log("Просим пользователя ввести входные данные для фильтрации");
        System.out.print("Введите порог для фильтра: ");
        int f = 0;
        while (true) {
            try {
                f = Integer.parseInt(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                logger.log("Пользователь ввёл некорректные данные для порога фильтра");
                System.out.print("Введите целое число: ");
            }
        }

        Filter filter = new Filter(f);
        List<Integer> filteredList = filter.filterOut(list);
        
        logger.log("Выводим результат на экран");
        System.out.print("Отфильтрованный список: ");
        for (Integer num : filteredList) {
            System.out.print(num + " ");
        }
        System.out.println();

        logger.log("Завершаем программу");

        scanner.close();
    }
}