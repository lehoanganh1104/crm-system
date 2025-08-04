package com.example.domain.valueobject;

import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Access(AccessType.FIELD)
@EqualsAndHashCode
@NoArgsConstructor
public class Username {

    @Getter
    private String value;

    public Username(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Username must not be empty");
        }
        this.value = value.trim();
    }

    @Override
    public String toString() {
        return value;
    }
}
