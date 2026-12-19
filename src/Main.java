import Point.Line;
import Point.MyArray;
import Point.Point;
import java.util.Scanner;

public class Main {
   private final Scanner scanner;

    public Main() {
        this.scanner = new Scanner(System.in);
    }

    int readInt2() {
      while(true) {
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
      while(true) {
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
      while(true) {
         int x = this.readInt();
         if (x >= min && x <= max) {
            return x;
         }
         System.out.println("Ошибка! Требуется число от " + min + " до " + max);
      }
   }

    public interface Comparable<T>{
        int compare(T o);
    } 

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

    void menu2() {
       MyArray<Line> lines =  new MyArray<>();  
       
       int choice = 1;

       while(choice < 7){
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
        }

        else if (choice == 2) {
            // Вывести все линии
            if (lines.isEmpty()) {
                System.out.println("Массив пуст.");
            } else {
                System.out.println("Все линии:");
                for (int i = 0; i < lines.size(); i++) {
                    System.out.println(i + ": " + lines.get(i));
                }
            }
        }

        else if (choice == 3) {
            // Количество линий
            System.out.println("Количество линий: " + lines.size());
        }

        else if (choice == 4) {
            // Получить элемент по индексу
            if (lines.isEmpty()) {
                System.out.println("Массив пуст — элементов нет.");
            } else {
                System.out.print("Введите индекс (0.." + (lines.size() - 1) + "): ");
                int index = readIntInRange(0, lines.size() - 1);
                System.out.println("Элемент по индексу " + index + ": " + lines.get(index));
            }
        }

        else if (choice == 5) {
            // Заменить элемент по индексу
            if (lines.isEmpty()) {
                System.out.println("Массив пуст — заменять нечего.");
            } else {
                System.out.print("Введите индекс (0.." + (lines.size() - 1) + "): ");
                int index = readIntInRange(0, lines.size() - 1);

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
                lines.set(index, line);

                System.out.println("Элемент по индексу " + index + " заменён.");
            }
        }

        else if (choice == 6) {
            // Удалить элемент по индексу
            if (lines.isEmpty()) {
                System.out.println("Массив пуст — удалять нечего.");
            } else {
                System.out.print("Введите индекс (0.." + (lines.size() - 1) + "): ");
                int index = readIntInRange(0, lines.size() - 1);
                Line removed = lines.remove(index);
                System.out.println("Удалена линия: " + removed);
            }
        }
    }

        System.out.println("Возврат в главное меню.");


    }

    public static void main(String[] args){
        Main app = new Main();
        app.menu2();
    }
}
