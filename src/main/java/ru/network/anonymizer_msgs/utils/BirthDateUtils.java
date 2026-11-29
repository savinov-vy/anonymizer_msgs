package ru.network.anonymizer_msgs.utils;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Нормализатор даты рождения.
 *
 * Основной формат: ДД.ММ.ГГГГ (российский).
 * Поэтому "06.12.2006" трактуется как 6 декабря 2006, а не 12 июня.
 *
 * Поддерживаемые варианты ввода:
 *   12.06.2006, 12/06/2006, 12-06-2006, 12 06 2006
 *   12.06.06
 *   2006.06.12, 2006-06-12 (ISO)
 *   12 июня 2006, 12 июнь 2006, 12 июн 2006
 *   12 Jun 2006, June 12, 2006, Jun 12 2006
 *   12.06.2006г., 12.06.2006 г., 12.06.2006.
 */
public final class BirthDateUtils {

    public static String normalizeAgeFormat(LocalDate birthDate) {
        if (birthDate == null) {
            return "";
        }

        int years = Period.between(birthDate, LocalDate.now()).getYears();

        // Если дата рождения в будущем
        if (years < 0) {
            return "";
        }

        return ", " + years;
    }

}