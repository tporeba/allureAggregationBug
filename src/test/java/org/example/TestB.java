package org.example;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class TestB {
    @BeforeAll
    static void setup() {
        throw new RuntimeException("setup failed in TestB");
    }

    @Test
    void test1() {}
}