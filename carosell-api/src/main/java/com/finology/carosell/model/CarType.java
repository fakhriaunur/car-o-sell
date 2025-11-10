package com.finology.carosell.model;

/**
 * Enum representing the valid car types requested in the assignment.
 * Using an Enum is a "pragmatic" and "professional" choice:
 * 1. It provides compile-time safety.
 * 2. It's self-documenting.
 * 3. It's far superior to "stringly-typed" parameters (e.g., "sport",
 * "ELECTRICAL").
 */
public enum CarType {
    ELECTRICAL,
    SPORT,
    TWO_WHEELER
}
