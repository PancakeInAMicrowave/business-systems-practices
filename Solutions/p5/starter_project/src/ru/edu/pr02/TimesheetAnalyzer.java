package ru.edu.pr02;

public class TimesheetAnalyzer {
    public static int[] parseHours(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("Пустая строка");
        }

        String[] values = line.trim().split("\\s+");

        if (values.length != 5) {
            throw new IllegalArgumentException("Массив должен содержать ровно 5 значений");
        }

        int[] hours = new int[5];

        for (int i = 0; i < values.length; i++) {
            try {
                hours[i] = Integer.parseInt(values[i]);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(
                    "Ошибка в " + (i + 1)
                );
            }

            if (hours[i] < 0 || hours[i] > 15) {
                throw new IllegalArgumentException(
                    "Ошибка в " + (i + 1)
                );
            }
        }

        return hours;
    }

public static int total(int[] hours) {
    validate(hours);

    int sum = 0;

    for (int h : hours) {
        sum += h;
    }

    return sum;
}

public static double average(int[] hours) {
    return (double) total(hours) / 5;
}

public static int overtimeDays(int[] hours) {
    validate(hours);

    int count = 0;

    for (int h : hours) {
        if (h > 8) {
            count++;
        }
    }

    return count;
}

public static int weeklyOvertime(int[] hours) {
    return Math.max(0, total(hours) - 40);
}

private static void validate(int[] hours) {
    if (hours == null || hours.length != 5) {
        throw new IllegalArgumentException(
            "Массив должен содержать ровно 5 значений"
        );
    }

    for (int i = 0; i < hours.length; i++) {
        if (hours[i] < 0 || hours[i] > 15) {    
            throw new IllegalArgumentException(
                "Ошибка в " + (i + 1)
            );
        }
    }
}
}
