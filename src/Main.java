public class Main {
    public static void main(String[] args) {
        /// Задача 1
        System.out.println("Задача 1");
        int firstFriday = 5;
        for (int i1 = 1; i1 <= 31; i1++) {
            if (firstFriday == i1) {
                System.out.println("Сегодня пятница, " + i1 + "-е число. Необходимо подготовить отчет");
                firstFriday += 7;
            }
        }


        /// Задача 2
        System.out.println("Задача 2");
        int totalDistance1 = 42195;
        int currentDistance1 = 0;
        do {
            currentDistance1++;
            if (currentDistance1 % 500 == 0) {
                System.out.println("Держитесь! Осталось " + (totalDistance1 - currentDistance1) + " метров");
            }
        } while (currentDistance1 < totalDistance1);


        int totalDistance2 = 42195;
        int currentDistance2 = 0;
        for (; currentDistance2 < totalDistance2; ) {
            currentDistance2++;
            if (currentDistance2 % 500 == 0) {
                System.out.println("Держитесь! Осталось " + (totalDistance2 - currentDistance2) + " метров");
            }
        }

        /// Задача 3
        System.out.println("Задача 3");
        int deposit1 = 600;
        int i31 = 0;
        while (deposit1 > 0) {
            i31++;
            if (i31 % 5 == 0) {
                continue;
            }
            deposit1 -= 100;
        }
        System.out.println("Данной суммы хватит на " + i31 + " дней");


        int deposit2 = 800;
        int i32 = 0;
        for (; deposit2 > 0;){
            i32++;
            if (i32 % 5 == 0) {
                continue;
            }
            deposit2 -= 100;
        }
        System.out.println("Данной суммы хватит на " + i32 + " дней");


        /// Задача 4
        System.out.println("Задача 4");
        int month = 1;
        double total4 = 0;
        String strTotal;
        while (true){
            total4 = total4 + 15000;
            month++;

            if (month % 6 == 0){
                total4 = total4 + (total4 * 0.07);
            }

            strTotal = String.format("%.2f", total4);
            System.out.println("Месяц: " + month + ". Накопленная сумма: " + strTotal);

            if (total4 > 12000000){
                break;
            }
        }


        /// Задача 5
        System.out.println("Задача 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats < 3){
            minute++;
            if (minute % 10 == 0){
                overheats++;
                minute += 2;

                System.out.println("Устройство перегрелось");
                continue;
            }else {
                charge += 2;
            }
        }
        System.out.println("Время зарядки составило " + minute + " минут");
    }
}