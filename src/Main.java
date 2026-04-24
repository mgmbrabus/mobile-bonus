
public class Main {
    public static void main(String[] args) {

        int balance = 100;   // текущий счёт
        int refill = 300;   // пополнение
        int bonus = 0;       // бонус

        if (refill > 1000) {
            bonus = refill / 100;
        }

        int total = balance + refill + bonus;

        System.out.println("Бонус: " + bonus);
        System.out.println("Итоговый счёт: " + total);
    }
}