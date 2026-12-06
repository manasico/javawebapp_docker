
package com.example.javamavenjunithelloworld;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloAppTest {

    @Test
    public void testMain() {
        String[] args = {"1"};
        assertEquals(0, HelloApp.run(args));
    }

    @Test
    public void testBogusArgument() {
        String[] args = {"bicycle"};

        assertEquals(
            HelloApp.EXIT_STATUS_PARAMETER_NOT_UNDERSTOOD,
            HelloApp.run(args)
        );
    }

    @Test
    public void testTooHighArgument() {
        String[] args = {"999"};

        assertEquals(
            HelloApp.EXIT_STATUS_HELLO_FAILED,
            HelloApp.run(args)
        );
    }

    @Test
    public void testNegativeArgument() {
        String[] args = {"-1"};

        assertEquals(
            HelloApp.EXIT_STATUS_HELLO_FAILED,
            HelloApp.run(args)
        );
    }

    @Test
    public void testDefaultArgument() {
        String[] args = {};

        assertEquals(0, HelloApp.run(args));
    }

    @Test
    public void classInstanceForCodeCoverageTest() {
        new HelloApp();
    }
}
