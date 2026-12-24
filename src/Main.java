import Point.Line;
import Point.MyArray;
import Point.Point;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;


public class Main {
    private final Scanner scanner;

    public Main() {
        this.scanner = new Scanner(System.in, "CP866");
        System.setOut(new PrintStream(System.out, true, Charset.forName("CP866")));
    }

    int readInt2() {
        while (true) {
            String input = this.scanner.nextLine().strip();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException var3) {
                System.out.println("Ошибка! Введите целое число!");
                System.out.print("Введите цифру: ");
            }
        }
    }

    int readInt() {
        while (true) {
            System.out.print("Введите цифру: ");
            if (this.scanner.hasNextInt()) {
                int value = this.scanner.nextInt();
                this.scanner.nextLine();
                return value;
            }
            System.out.println("Ошибка! Это не число.");
            this.scanner.nextLine();
        }
    }

    int readIntInRange(int min, int max) {
        while (true) {
            int x = this.readInt();
            if (x >= min && x <= max) {
                return x;
            }
            System.out.println("Ошибка! Требуется число от " + min + " до " + max);
        }
    }

// =================== Меню и методы задач ===================

    public interface Comparable<T> {
        int compare(T o);
    }

    // метод читает корректное (>0) число этажей и создаёт Home1
    Home1 readHome(String prompt) {
        while (true) {
            System.out.print(prompt);
            int floor = readInt2();
            if (floor <= 0) {
                System.out.println("Ошибка! Количество этажей должно быть положительным.");
                continue;                       // идём на новый круг
            }
            return new Home1(floor);            // сюда попадёт только floor > 0
        }
    }

    // меню к заданию 1.3 - Сравнимое
    void menu1() {
        Home1 home1 = readHome("Введите количество этажей для первого дома: ");
        Home1 home2 = readHome("Введите количество этажей для второго дома: ");

        System.out.println("Первый дом: ");
        home1.show();
        System.out.println("Второй дом: ");
        home2.show();

        int result = home1.compare(home2);

        if (result < 0) {
            System.out.println("Первый дом меньше второго.");
        } else if (result > 0) {
            System.out.println("Первый дом больше второго.");
        } else {
            System.out.println("Дома равны.");
        }
    }

    // меню к заданию 1.6 - Обобщенный изменяемый массив
    void menu2() {
        MyArray<Line> lines = new MyArray<>();

        int choice = 0;

        while (choice != 7) {
            System.out.println("\n==== Меню ====");
            System.out.println("1 - создать линию");
            System.out.println("2 - вывести все линии");
            System.out.println("3 - узнать количество линий");
            System.out.println("4 - получить элемент по индексу");
            System.out.println("5 - заменить элемент по индексу");
            System.out.println("6 - удалить элемент по индексу");
            System.out.println("7 - вернуться в меню");

            choice = readIntInRange(1, 7);

            if (choice == 1) {
                // Создать линию и сразу добавить в массив
                System.out.print("Введите координату x для первой точки: ");
                int x1 = readInt2();
                System.out.print("Введите координату y для первой точки: ");
                int y1 = readInt2();
                System.out.print("Введите координату x для второй точки: ");
                int x2 = readInt2();
                System.out.print("Введите координату y для второй точки: ");
                int y2 = readInt2();

                Point point1 = new Point(x1, y1);
                Point point2 = new Point(x2, y2);

                Line line = new Line(point1, point2);
                lines.add(line);
                System.out.println("Линия создана и добавлена: " + line);
            } else if (choice == 2) {
                // Вывести все линии
                if (lines.isEmpty()) {
                    System.out.println("Массив пуст.");
                } else {
                    System.out.println("Все линии:");
                    for (int i = 0; i < lines.size(); i++) {
                        System.out.println(i + ": " + lines.get(i));
                    }
                }
            } else if (choice == 3) {
                // Количество линий
                System.out.println("Количество линий: " + lines.size());
            } else if (choice == 4) {
                // Получить элемент по индексу
                if (lines.isEmpty()) {
                    System.out.println("Массив пуст — элементов нет.");
                } else {
                    System.out.print("Введите индекс (0.." + (lines.size() - 1) + "): ");
                    int index = readIntInRange(0, lines.size() - 1);
                    System.out.println("Элемент по индексу " + index + ": " + lines.get(index));
                }
            } else if (choice == 5) {
                // Заменить элемент по индексу
                if (lines.isEmpty()) {
                    System.out.println("Массив пуст — заменять нечего.");
                } else {
                    System.out.print("Введите индекс (0.." + (lines.size() - 1) + "): ");
                    int index = readIntInRange(0, lines.size() - 1);

                    System.out.print("Введите координату x для точки №1: ");
                    int x1 = readInt2();
                    System.out.print("Введите координату y для точки №1: ");
                    int y1 = readInt2();
                    System.out.print("Введите координату x для точки №2: ");
                    int x2 = readInt2();
                    System.out.print("Введите координату y для точки №2: ");
                    int y2 = readInt2();

                    Point point1 = new Point(x1, y1);
                    Point point2 = new Point(x2, y2);

                    Line line = new Line(point1, point2);
                    lines.set(index, line);

                    System.out.println("Элемент по индексу " + index + " заменён.");
                }
            } else if (choice == 6) {
                // Удалить элемент по индексу
                if (lines.isEmpty()) {
                    System.out.println("Линий нет — удалять нечего.");
                } else {
                    System.out.print("Введите индекс (0.." + (lines.size() - 1) + "): ");
                    int index = readIntInRange(0, lines.size() - 1);
                    Line removed = lines.remove(index);
                    System.out.println("Удалена линия: " + removed);
                }
            } else {
                System.out.println("Возврат в главное меню.");
            }
        }
    }

    // метод принимает список чисел, заполняет его значениями от 1 до 100
    @SuppressWarnings("unchecked")
    public static <T extends Object> void fillList(List<T> list) {
        for (int i = 1; i < 101; i++) {
            list.add((T) Integer.valueOf(i));
        }
    }

    // меню к заданию 2.4 - Заполнение списка
    void menu3() {
        List<Object> list1 = new ArrayList<>();
        fillList(list1);

        List<Integer> list2 = new ArrayList<>();
        fillList(list2);

        List<Number> list3 = new ArrayList<>();
        fillList(list3);

        int choice = 0;
        while (choice != 4) {
            System.out.println("\nМеню списков:");
            System.out.println(" 1 - Object\n 2 - Integer\n 3 - Number \n 4 - вернуться в главное меню");
            choice = readIntInRange(1, 4);

            if (choice == 1) {
                for (Object i : list1) {
                    System.out.print(i + " ");
                }
                System.out.println();
            } else if (choice == 2) {
                for (Object i : list2) {
                    System.out.print(i + " ");
                }
                System.out.println();
            } else if (choice == 3) {
                for (Object i : list3) {
                    System.out.print(i + " ");
                }
                System.out.println();
            } else {
                System.out.println("Возврат в главное меню.");
            }
        }
    }

    interface Function<T, P> {
        P apply(T value);
    }

    public static <T, P> List<P> transform(List<T> list, Function<T, P> func) {
        List<P> res = new ArrayList<>();
        for (T i : list) {
            res.add(func.apply(i));
        }
        return res;
    }

    // меню к заданию 3.1 - Функция
    void menu4() {
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n==== Меню: ====");
            System.out.println("1 - список строк");
            System.out.println("2 - список чисел");
            System.out.println("3 - список массивов");
            System.out.println("4 - вернуться в меню");

            choice = readIntInRange(1, 4);

            if (choice == 1) {
                System.out.print("Введите количество строк: ");
                int n = readInt2();

                List<String> strings = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите строку " + (i + 1) + ": ");
                    strings.add(scanner.nextLine());
                }

                List<Integer> lengths = transform(strings, s -> s.length());
                System.out.println("Результат: " + lengths);

            } else if (choice == 2) {
                System.out.print("Введите количество чисел: ");
                int n = readInt2();

                List<Integer> nums = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите число " + (i + 1) + ": ");
                    nums.add(readInt2());
                }

                List<Integer> absNums = transform(nums, x -> Math.abs(x));
                System.out.println("Результат: " + absNums);

            } else if (choice == 3) {
                System.out.print("Введите количество массивов: ");
                int countArrays = readInt2();

                List<int[]> arrays = new ArrayList<>();
                for (int i = 0; i < countArrays; i++) {
                    System.out.print("Введите размер массива " + (i + 1) + ": ");
                    int size = readInt2();

                    int[] arr = new int[size];
                    for (int j = 0; j < size; j++) {
                        System.out.print("  arr[" + j + "] = ");
                        arr[j] = readInt2();
                    }
                    arrays.add(arr);
                }

                List<Integer> maxes = transform(arrays, arr -> {
                    int max = arr[0];
                    for (int x : arr) {
                        if (x > max) max = x;
                    }
                    return max;
                });
                System.out.println("Результат: " + maxes);

            } else {
                System.out.println("Возврат в главное меню.");
            }
        }
    }

    interface Filtr<T> {
        boolean test(T value);
    }

    public static <T> List<T> Sorting(List<T> list, Filtr<T> filtr) {
        List<T> res = new ArrayList<>();

        for (T i : list) {
            if (filtr.test(i)) res.add(i);
        }
        return res;
    }

    // меню к заданию 3.2 - Фильтр
    void menu5() {
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n==== Меню: ====");
            System.out.println("1 - список строк");
            System.out.println("2 - список чисел");
            System.out.println("3 - список массивов");
            System.out.println("4 - вернуться в меню");

            choice = readIntInRange(1, 4);

            if (choice == 1) {
                System.out.print("Введите количество строк: ");
                int n = readInt2();

                List<String> strings = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите строку " + (i + 1) + ": ");
                    strings.add(scanner.nextLine());
                }

                List<String> lengths = Sorting(strings, s -> s.length() > 2);
                System.out.println("Результат: " + lengths);

            } else if (choice == 2) {
                System.out.print("Введите количество чисел: ");
                int n = readInt2();

                List<Integer> nums = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите число " + (i + 1) + ": ");
                    nums.add(readInt2());
                }

                List<Integer> filtredNums = Sorting(nums, x -> x < 0);
                System.out.println("Результат: " + filtredNums);

            } else if (choice == 3) {
                System.out.print("Введите количество массивов: ");
                int countArrays = readInt2();

                List<int[]> arrays = new ArrayList<>();
                for (int i = 0; i < countArrays; i++) {
                    System.out.print("Введите размер массива " + (i + 1) + ": ");
                    int size = readInt2();

                    int[] arr = new int[size];
                    for (int j = 0; j < size; j++) {
                        System.out.print("  arr[" + j + "] = ");
                        arr[j] = readInt2();
                    }
                    arrays.add(arr);
                }

                List<int[]> negativeArrays = Sorting(arrays, arr -> {
                    for (int i : arr) {
                        if (i > 0) {
                            return false;
                        }
                    }
                    return true;
                });
                System.out.println("Результат: ");
                for (int[] arr : negativeArrays) {
                    System.out.println(Arrays.toString(arr));
                }

            } else {
                System.out.println("Возврат в главное меню.");
            }
        }
    }

    interface Reduct<T> {
        T method(T x, T y);
    }

    public static <T> T Reduction(List<T> list, T w, Reduct<T> red) {
        if (list == null) {
            System.out.println("Ошибка, список пуст");
        }

        T res = w;
        for (T i : list) {
            res = red.method(i, res);
        }

        return res;
    }

    // меню к заданию 3.3 - Сокращение
    void menu6() {
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n==== Меню: ====");
            System.out.println("1 - список строк");
            System.out.println("2 - список чисел");
            System.out.println("3 - список массивов");
            System.out.println("4 - вернуться в меню");

            choice = readIntInRange(1, 4);

            if (choice == 1) {
                System.out.print("Введите количество строк: ");
                int n = readInt2();

                List<String> strings = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите строку " + (i + 1) + ": ");
                    strings.add(scanner.nextLine());
                }

                String lengths = Reduction(strings, "", (a, b) -> a + b);
                System.out.println("Результат: " + lengths);

            } else if (choice == 2) {
                System.out.print("Введите количество чисел: ");
                int n = readInt2();

                List<Integer> nums = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите число " + (i + 1) + ": ");
                    nums.add(readInt2());
                }

                Integer filtredNums = Reduction(nums, 0, (a, b) -> a + b);
                System.out.println("Результат: " + filtredNums);

            } else if (choice == 3) {
                System.out.print("Введите количество списков: ");
                int countLists = readInt2();

                List<List<Integer>> lists = new ArrayList<>();
                for (int i = 0; i < countLists; i++) {
                    System.out.print("Введите размер списка " + (i + 1) + ": ");
                    int size = readInt2();

                    List<Integer> inner = new ArrayList<>();
                    for (int j = 0; j < size; j++) {
                        System.out.print("  элемент[" + j + "] = ");
                        inner.add(readInt2());
                    }
                    lists.add(inner);
                }

                // последовательно transform (3.3.1) + reduce (3.3.3)
                // Сначала превращаем каждый список в его размер, потом суммируем
                List<Integer> sizes = transform(lists, List::size);
                Integer total = Reduction(sizes, 0, (a, b) -> a + b);
                System.out.println("Общее количество элементов: " + total);
            } else {
                System.out.println("Возврат в главное меню.");
            }
        }
    }

    interface Supplier<P> {
        P get();
    }

    // Способ положить значение типа T в коллекцию типа P
    interface Accumulator<P, T> {
        void accept(P collection, T value);
    }

    public static <T, P> P collect(List<T> source, Supplier<P> creator, Accumulator<P, T> adder) {
        P result = creator.get();           // создаём пустую коллекцию
        for (T item : source) {
            adder.accept(result, item);     // кладём каждый элемент
        }
        return result;                      // возвращаем готовую коллекцию
    }

    // =================== Меню к заданию 3.4 - Коллекционирование ===================
    void menu7() {
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n==== Меню: Коллекционирование ====");
            System.out.println("1 - числа -> два подсписка (положительные / отрицательные)");
            System.out.println("2 - строки -> подсписки по длине");
            System.out.println("3 - строки -> набор без дубликатов");
            System.out.println("4 - вернуться в меню");

            choice = readIntInRange(1, 4);

            if (choice == 1) {
                System.out.print("Введите количество чисел: ");
                int n = readInt2();

                List<Integer> nums = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите число " + (i + 1) + ": ");
                    nums.add(readInt2());
                }

                // P = List<List<Integer>>: два пустых подсписка
                List<List<Integer>> groups = collect(
                        nums,
                        () -> {
                            List<List<Integer>> lists = new ArrayList<>();
                            lists.add(new ArrayList<>()); // [0] — положительные
                            lists.add(new ArrayList<>()); // [1] — отрицательные
                            return lists;
                        },
                        (collection, value) -> {
                            if (value > 0) {
                                collection.get(0).add(value);
                            } else if (value < 0) {
                                collection.get(1).add(value);
                            } // ноль можно пропустить или добавить по договорённости
                        }
                );

                System.out.println("Положительные: " + groups.get(0));
                System.out.println("Отрицательные: " + groups.get(1));

            } else if (choice == 2) {
                System.out.print("Введите количество строк: ");
                int n = readInt2();

                List<String> strings = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите строку " + (i + 1) + ": ");
                    strings.add(scanner.nextLine());
                }

                // P = Map<Integer, List<String>>: ключ — длина строки, значение — подсписок
                Map<Integer, List<String>> byLength = collect(
                        strings,
                        () -> new HashMap<Integer, List<String>>(),
                        (map, value) -> {
                            int len = value.length();
                            map.computeIfAbsent(len, k -> new ArrayList<>()).add(value);
                        }
                );

                System.out.println("Подсписки по длине: " + byLength);

            } else if (choice == 3) {
                System.out.print("Введите количество строк: ");
                int n = readInt2();

                List<String> strings = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите строку " + (i + 1) + ": ");
                    strings.add(scanner.nextLine());
                }

                // P = Set<String>: дубликаты отбрасываются
                Set<String> unique = collect(
                        strings,
                        () -> new HashSet<String>(),
                        (set, value) -> set.add(value)
                );

                System.out.println("Уникальные строки: " + unique);

            } else {
                System.out.println("Возврат в главное меню.");
            }
        }
    }

    // =================== ОБЩЕЕ МЕНЮ ===================
    void mainMenu() {
        int choice = 0;

        while (choice != 8) {
            System.out.println("\n========== ГЛАВНОЕ МЕНЮ ==========");
            System.out.println("1 - Задание 1.3 (Сравнимое)");
            System.out.println("2 - Задание 1.6 (Обобщённый массив)");
            System.out.println("3 - Задание 2.4 (Заполнение списка)");
            System.out.println("4 - Задание 3.1 (Функция)");
            System.out.println("5 - Задание 3.2 (Фильтр)");
            System.out.println("6 - Задание 3.3 (Сокращение)");
            System.out.println("7 - Задание 3.4 (Коллекционирование)");
            System.out.println("8 - Выход");
            System.out.print("Выберите пункт: ");

            choice = readIntInRange(1, 8);

            if (choice == 1) {
                menu1();
            } else if (choice == 2) {
                menu2();
            } else if (choice == 3) {
                menu3();
            } else if (choice == 4) {
                menu4();
            } else if (choice == 5) {
                menu5();
            } else if (choice == 6) {
                menu6();
            } else if (choice == 7) {
                menu7();
            } else {
                System.out.println("Выход из программы. До свидания!");
            }
        }
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.mainMenu();
    }
}