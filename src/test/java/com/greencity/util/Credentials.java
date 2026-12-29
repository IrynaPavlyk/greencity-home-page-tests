package com.greencity.util;

import org.junit.jupiter.api.Assumptions;

/**
 * Дані тестового користувача беруться зі змінних середовища,
 * щоб логін і пароль ніколи не потрапляли в репозиторій.
 * Якщо змінну не задано, тест пропускається (skipped), а не падає.
 */
public final class Credentials {

    private static final String EMAIL_VARIABLE = "GREENCITY_EMAIL";
    private static final String PASSWORD_VARIABLE = "GREENCITY_PASSWORD";

    private Credentials() {
    }

    public static String email() {
        return read(EMAIL_VARIABLE);
    }

    public static String password() {
        return read(PASSWORD_VARIABLE);
    }

    private static String read(String variable) {
        String value = System.getenv(variable);
        Assumptions.assumeTrue(value != null && !value.isBlank(),
                "Не задано змінну середовища " + variable);
        return value;
    }
}
