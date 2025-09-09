package ru.isu.aaaaa;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
/**
 *
 * @author Shvecov Evgeniy
 */
public class Aaaaa {

        public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        System.out.println("Осталось: " + ChronoUnit.DAYS.between(today, LocalDate.of(today.getYear() + 1, 1, 1)));
    }
}
