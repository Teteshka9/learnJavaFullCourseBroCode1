package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @ParameterizedTest
    @CsvSource({
            "'привет мир', 'Привет Мир'",
            "'здравствуй   мир', 'Здравствуй Мир'",
            "'это ТЕСТ', 'Это ТЕСТ'",
            "'', ''",
            "null, null"
    })
    @Test
    void capitalize(String input, String expected) {

        assertEquals(expected, Main.capitalize(input));
    }
}