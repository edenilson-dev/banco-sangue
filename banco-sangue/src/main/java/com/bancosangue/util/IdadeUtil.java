package com.bancosangue.util;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class IdadeUtil {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static Integer calcularIdade(String data) {
        if (data == null || data.isBlank()) return null;
        try {
            LocalDate nascimento = LocalDate.parse(data, FORMATTER);
            return Period.between(nascimento, LocalDate.now()).getYears();
        } catch (Exception e) {
            return null;
        }
    }
}