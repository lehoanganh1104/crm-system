package com.example.domain.listening.enums;

import org.springframework.data.domain.Sort;

public enum SortDirection {
    ASC,
    DESC;

    public static Sort.Direction toSpringDirection(SortDirection direction) {
        return direction == DESC ? Sort.Direction.DESC : Sort.Direction.ASC;
    }
}
