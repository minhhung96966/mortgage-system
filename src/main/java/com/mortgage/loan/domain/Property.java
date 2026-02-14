package com.mortgage.loan.domain;

import java.util.Objects;

public final class Property {

    private final Money value;
    private final String address;

    public Property(Money value, String address) {
        if (value == null) {
            throw new IllegalArgumentException("Property value must not be null");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Address must not be null or blank");
        }
        this.value = value;
        this.address = address.trim();
    }

    public Money getValue() {
        return value;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Property property = (Property) o;
        return Objects.equals(value, property.value) && Objects.equals(address, property.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value, address);
    }
}
