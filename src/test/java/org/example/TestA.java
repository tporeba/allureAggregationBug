package org.example;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class TestA {
    @BeforeAll
    static void setup() {
        throw new RuntimeException("setup failed in TestA");
    }

    @Test
    void test1() {}
}