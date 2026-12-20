public class Date implements Comparable<Date> {
    private int day;
    private int month;
    private int year;

    private static final String[] MONTH_NAMES = {
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    };
    private static final String[] DAY_NAMES = {
        "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"
    };

    // Конструктор по умолчанию: 1 января 2000
    public Date() {
        this(1, 1, 2000);
    }

    // Конструктор с параметрами + проверка
    public Date(int day, int month, int year) {
        if (!isValid(day, month, year)) {
            throw new IllegalArgumentException(
                "Invalid date: " + day + "/" + month + "/" + year);
        }
        this.day = day;
        this.month = month;
        this.year = year;
    }

    // ---------- вспомогательные методы ----------
    private static boolean isLeapYear(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

    private static int daysInMonth(int m, int y) {
        switch (m) {
            case 2:  return isLeapYear(y) ? 29 : 28;
            case 4: case 6: case 9: case 11: return 30;
            default: return 31;
        }
    }

    private static boolean isValid(int d, int m, int y) {
        if (y < 1 || y > 9999) return false;
        if (m < 1 || m > 12) return false;
        return d >= 1 && d <= daysInMonth(m, y);
    }

    // Сколько дней прошло с 1 января 1 года (этот день = 0)
    private int toDays() {
        int y = year - 1;
        int days = y * 365 + y / 4 - y / 100 + y / 400; // дни в прошлых годах
        for (int m = 1; m < month; m++) {
            days += daysInMonth(m, year);               // дни в прошлых месяцах
        }
        days += day - 1;                                // дни текущего месяца
        return days;
    }

    // ---------- методы из задания ----------
    public boolean isValidDate() {
        return isValid(day, month, year);
    }

    public void updateDate(int d, int m, int y) {
        if (!isValid(d, m, y)) {
            throw new IllegalArgumentException(
                "Cannot update, invalid date: " + d + "/" + m + "/" + y);
        }
        this.day = d;
        this.month = m;
        this.year = y;
    }

    public String getDayOfWeek() {
        // 1 января 1 года (по григорианскому календарю) — понедельник
        return DAY_NAMES[toDays() % 7];
    }

    public int calculateDifference(Date otherDate) {
        return Math.abs(this.toDays() - otherDate.toDays());
    }

    public void printDate() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return MONTH_NAMES[month - 1] + " " + day + ", " + year;
    }

    @Override
    public int compareTo(Date other) {
        if (this.year != other.year)   return Integer.compare(this.year, other.year);
        if (this.month != other.month) return Integer.compare(this.month, other.month);
        return Integer.compare(this.day, other.day);
    }
}
