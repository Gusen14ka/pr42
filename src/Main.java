import java.util.Formatter;
import java.util.Date;

public class Main {
    public static void main(String[] args){
        // Задание 1
        Formatter form = new Formatter();

        boolean bl = true;
        char ch = 'A';
        int num = 5;
        double doubl = 5.5;
        String str = "ABC";

        form.format("Логическое значение: %b%n", bl);
        form.format("Символ: %c%n", ch);
        form.format("Целое число: %d%n", num);
        form.format("Число с плавающей точкой: %.2f%n", doubl);
        form.format("Строка: %s", str);

        System.out.println(form);
        form.close();

        // Задание 2
        /*
         * Метод flush() используется для сброса буфера форматтера и вывода возможно оставшихся в нём данных в поток вывода
         * То есть flush() гарантированно выводит в поток всё что есть в форматтере
         */
        Formatter form2 = new Formatter(System.out);
        form2.format("Пример для задания %d%n", 2);
        form2.flush();
        form2.format("Пример для задания %d после flush%n", 2);

        // Задание 3
        Date now = new Date();

        form2.format("Полное время: %tH:%tM:%tS%n", now, now, now);
        form2.format("Дата: %td.%tm.%tY%n", now, now, now);
        form2.format("День недели: %tA%n", now);
        form2.format("Месяц: %tB%n", now);
        form2.format("Год: %tY%n", now);
        form2.close();

    }
}
