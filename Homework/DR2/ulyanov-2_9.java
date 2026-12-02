import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Ulyanov2_9 {
    public static void main(String[] args) {
        LocalDate firstFriday = null;
        LocalDate previousFriday = null;
        long longest = 0;

        for (LocalDate date = LocalDate.of(2000, 1, 13);
                date.getYear() < 2400; date = date.plusMonths(1)) {
            if (date.getDayOfWeek() == DayOfWeek.FRIDAY) {
                if (firstFriday == null) {
                    firstFriday = date;
                } else {
                    long days = ChronoUnit.DAYS.between(previousFriday, date) - 1;
                    longest = Math.max(longest, days);
                }
                previousFriday = date;
            }
        }

        long betweenCycles = ChronoUnit.DAYS.between(previousFriday, firstFriday.plusYears(400)) - 1;
        System.out.println(Math.max(longest, betweenCycles));
    }
}
