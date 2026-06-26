package com.ironhack.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class MenuOptionTest {

    @Test
    void fromValue_shouldReturnMatchingOption() {
        assertEquals(MenuOption.ADD_BOOK, MenuOption.fromValue(1));
        assertEquals(MenuOption.EXIT, MenuOption.fromValue(9));
    }

    @Test
    void fromValue_shouldReturnNullForInvalidValue() {
        assertNull(MenuOption.fromValue(99));
    }
}
