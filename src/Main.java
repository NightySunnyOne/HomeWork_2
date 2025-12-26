public class Main {
    public static void main(String[] args) {
        //Задача 1
        int age_1 = 21;
        if (age_1 > 18) {
            System.out.println("Если возраст человека равен " + age_1 + ", то он достиг совершеннолетия");
        }
        int age_2 = 16;
        if (age_2 <= 18) {
            System.out.println("Если возраст человека равен " + age_2 + ", то он не достиг совершеннолетия, нужно подождать");
        }
        //Задача 2
        int temperature_1 = 6;
        if (temperature_1 >= 5) {
            System.out.println("На улице ниже " + temperature_1 + " градусов, нужно надеть шапку");
        }
        int temperature_2 = 4;
        {
            System.out.println("На улице " + temperature_2 + " градусов, можно идти без шапки");
        }
        //Задача 3
        int speed_1 = 70;
        if (speed_1 > 61) {
            System.out.println("Если скорость " + speed_1 + ", придется заплатить штраф");
        }
        int speed_2 = 54;
        if (speed_2 <= 60) {
            System.out.println("Если скорость " + speed_2 + ", можно ездить спокойно");
        }
        //Задача 4
        int people2_6 = 6;
        if (people2_6 <=6 && people2_6 >= 2) {
            System.out.println("Если возраст человека равен " + people2_6 + ", то ему нужно ходить в детский сад");
        }
        int people7_17 = 17;
        if (people7_17 > 16 && people7_17 >= 7) {
            System.out.println("Если возраст человека равен " + people7_17 + ", то ему нужно ходить в школу");
        }
        int people18_24 = 24;
        if (people18_24 == 24 && people18_24 >= 18) {
            System.out.println("Если возраст человека равен " + people18_24 + ", то ему нужно ходить в университет");
        }
        int people25 = 37;
        if (people25 >= 25) {
            System.out.println("Если возраст человека равен " + people25 + ", то ему нужно ходить на работу");
        }
        //Задача 5
        int baby5 = 4;
        if (baby5 >= 1) {
            System.out.println("Если возраст ребенка равен " + baby5 + ", то ему нельзя кататься на аттракционе");
        }
        int baby5_14 = 13;
        if (baby5_14 <= 14 || baby5_14 == 5) {
            System.out.println("Если возраст ребенка равен " + baby5_14 + ", то ему можно кататься на аатракционе в сопровождении взрослого");
        }
        int baby14 = 16;
        if (baby14 < 20) {
            System.out.println("Если возраст ребенка равен " + baby14 + ", то ему можно кататься без сопровождения взрослого");
        }
        //Задача 6
        int allPlaces = 102;
        int seatingPleace = 60;
        int people = 75;
        if (seatingPleace <= people) {
            System.out.println("Сидячие места в вагоне уже забиты");
        } else {
            System.out.println("В вагоне остались только сидячие места");
        }
        //Задача 7
        int one = 1;
        int two = 2;
        int three = 3;
        if (one > two && one > three) {
            System.out.println("Первое число самое большое");
        } else if (two > one && two > three) {
            System.out.println("Второе число самое большое");
        } else {
            System.out.println("Третье число самое большое");
        }
    }
    }