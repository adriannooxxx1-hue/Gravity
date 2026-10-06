import java.util.Scanner;   //подключаем класс для чтения данных с клавиатуры
import java.util.InputMismatchException;   //подключаем класс исключения, которое бросает Scanner при нечисловом вводе

//Автор: Луговик Е.С.
//Задание: Определить силу притяжения F между телами массы m1 и m2, находящимся на расстоянии r друг от друга

public class Gravity {
    public static void main(String[] args) {    //точка входа в программу
        //String[] args - сюда могут прийти аргументы командной строки
        //(раньше не использовались, теперь используем для CLI-интерфейса)

        //обработка подсказки help/--help
        // если передан ровно один аргумент и это "help" или "--help" - печатаем подсказку и выходим
        if (args.length == 1 && (args[0].equals("help") || args[0].equals("--help"))) {
            printHelp();
            return; // return здесь просто завершает main, дальше код не выполняется
        }

        double m1, m2, r;   //объявляем переменные заранее, т.к. заполнять их будем в разных ветках ниже

        if (args.length == 3) {
            //режим командной строки: пользователь сразу передал m1, m2, r как аргументы
            //Double.parseDouble - метод, который превращает строку (текст из args) в число double
            try {      //(конструкция обработки ошибок)если внутри try происходить ошибка нужного типа, выполнение сразу прыгает в catch минуя остатот try
                m1 = Double.parseDouble(args[0]);
                m2 = Double.parseDouble(args[1]);
                r  = Double.parseDouble(args[2]);
            } catch (NumberFormatException e) {
                //е - переменная, в нее кладется объект самого исключения
                //NumberFormatException - бросается, если строку нельзя превратить в число (например, args[0] = "abc")
                System.out.println("Ошибка: аргументы должны быть числами. Пример: java Gravity 10 10 2");
                return;
            }

        } else if (args.length == 0) {
            //режим интерактивного ввода: аргументов нет, спрашиваем данные как раньше

            //создаём объект для считывания ввода пользователя
            Scanner scanner = new Scanner(System.in);   //настроенный на чтение из system.in (стандартный ввод, то есть клавиатура)

            //System - это встроенный класс java, который даёт доступ к системным вещам (ввод, вывод, время и т.д.)
            //out - это объект внутри System, который отвечает конкретно за вывод текста на экран (в консоль)

            try {
                System.out.print("Введите массу первого тела (кг): ");  //запрашиваем у пользователя массу первого тела
                //выводит текст на экран без перехода на новую строку (в отличие от println)
                m1 = scanner.nextDouble();   //scanner.nextDouble - метод объекта scanner, который ждёт, пока пользователь
                //введёт число, и возвращает его как double

                System.out.print("Введите массу второго тела (кг): ");
                m2 = scanner.nextDouble();

                System.out.print("Введите расстояние между телами (м): ");
                r = scanner.nextDouble();

            } catch (InputMismatchException e) {
                //InputMismatchException - бросается методом nextDouble(), если пользователь ввёл не число (например, буквы)
                System.out.println("Ошибка: нужно вводить число.");
                return;
            } finally {
                //finally выполняется всегда - и если всё прошло успешно, и если было исключение
                //закрываем сканер, чтобы освободить ресурс
                scanner.close();
            }

        } else {
            //передано какое-то другое количество аргументов (1 не-help, 2, 4...) - непонятно, что делать
            System.out.println("Неверное количество аргументов.");
            printHelp();
            return;
        }

        //вычисление вынесено в отдельный класс GravityCalculator (отдельный модуль)
        try {
            double F = GravityCalculator.calculateForce(m1, m2, r); //передаёт m1, m2 и r в модуль GravityCalculator и получает
            //обратно готовый результат - силу притяжения - и кладёт его в переменную

            //выводим результат в экспоненциальном формате с 6 знаками после точки
            System.out.printf("Сила притяжения F = %.6e Н%n", F);   //%n - аналог \n - переход на новую строку

        } catch (IllegalArgumentException e) {
            //GravityCalculator бросает это исключение, если r <= 0 - ловим его здесь, чтобы программа не упала,
            //а вывела понятное сообщение об ошибке (e.getMessage() - текст, который был передан в throw(GravityCalculator))
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // отдельный метод (виден только в Gravity, снаружи вызвать нельзя) с подсказкой по использованию - вынесен из main, чтобы не загромождать его
    private static void printHelp() {
        System.out.println("Использование:");
        System.out.println("  java Gravity                  - интерактивный ввод данных.");
        System.out.println("  java Gravity m1 m2 r          - расчёт по аргументам командной строки.");
        System.out.println("  java Gravity help | --help    - показать эту подсказку.");
        System.out.println("Пример: java Gravity 10 10 2");
    }
}