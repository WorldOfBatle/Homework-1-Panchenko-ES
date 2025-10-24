public class Main {

    /*
     * 1) Создать переменные всех пройденных типов данных и инициализировать их значения.
     * 2) Написать метод, которому в качестве параметра передается строка, обозначающая имя.
     * Метод должен вывести в консоль сообщение «Привет, указанное_имя!».
     * 3) Написать метод, которому в качестве параметра передается целое число.
     * Метод должен вернуть true, если число отрицательное, и вернуть false если положительное.
     * 4) Написать метод, которому в качестве параметра передается целое число, метод должен напечатать в консоль,
     * положительное ли число передали или отрицательное.
     * 5) Написать метод, который выводит последовательность чисел от 1000 до 0, кратных 3.
     */

    public static void main(String[] args) {
        // 1) Переменные всех пройденных типов
        byte age = 25;
        short temperature = -15;
        int currentYear = 2025;
        long population = 8045000000L; // L для long
        float weight = 72.5f;             // f для float
        double pi = 3.141592;
        char grade = 'A';
        boolean isJavaFun = true;
        String greeting = "Привет, Java!";

        // Вывод переменных
        System.out.println("== Демонстрация инициализированных переменных ==");
        System.out.println("byte (age): " + age);
        System.out.println("short (temperature): " + temperature);
        System.out.println("int (currentYear): " + currentYear);
        System.out.println("long (population): " + population);
        System.out.println("float (weight): " + weight);
        System.out.println("double (pi): " + pi);
        System.out.println("char (grade): " + grade);
        System.out.println("boolean (isJavaFun): " + isJavaFun);
        System.out.println("String (greeting): " + greeting);
        System.out.println();

        // 2) Приветствие по имени
        greet("Евгений");
        greet("Мир");
        System.out.println();

        // 3) Проверка на отрицательность (true/false)
        int n1 = -7;
        int n2 = 15;
        int n3 = 0;
        System.out.println("isNegative(" + n1 + ") -> " + isNegative(n1));
        System.out.println("isNegative(" + n2 + ") -> " + isNegative(n2));
        System.out.println("isNegative(" + n3 + ") -> " + isNegative(n3));
        System.out.println();

        // 4) Печать знака числа
        printSign(n1);
        printSign(n2);
        printSign(n3);
        System.out.println();

        // 5) Числа от 1000 до 0, кратные 3
        System.out.println("== Числа от 1000 до 0, которые делятся на 3 без остатка ==");
        printMultiplesOfThree();
    }

    // 2) Метод приветствия
    public static void greet(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Привет, незнакомец!");
        } else {
            System.out.println("Привет, " + name + "!");
        }
    }

    // 3) true, если число отрицательное; false, если положительное
    public static boolean isNegative(int number) {
        return number < 0;
    }

    // 4) Печать, положительное или отрицательное
    public static void printSign(int number) {
        if (number > 0) {
            System.out.println("Число " + number + " — положительное.");
        } else if (number < 0) {
            System.out.println("Число " + number + " — отрицательное.");
        } else {
            System.out.println("Число " + number + " — ноль.");
        }
    }

    // 5) Вывод всех чисел от 1000 до 0, кратных 3
    public static void printMultiplesOfThree() {
        for (int x = 1000; x >= 0; x--) {
            if (x % 3 == 0) {
                System.out.println(x);
            }
        }
    }
}
