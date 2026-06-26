package com.ironhack.model;

public enum MenuOption {
    ADD_BOOK(1),
    SEARCH_BY_TITLE(2),
    SEARCH_BY_CATEGORY(3),
    SEARCH_BY_AUTHOR(4),
    LIST_ALL_BOOKS(5),
    ISSUE_BOOK(6),
    LIST_BOOKS_BY_USN(7),
    LIST_BOOKS_DUE_TODAY(8),
    EXIT(9);

    private final int value;

    MenuOption(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static MenuOption fromValue(int value) {
        for (MenuOption option : values()) {
            if (option.value == value) {
                return option;
            }
        }
        return null;
    }
}
