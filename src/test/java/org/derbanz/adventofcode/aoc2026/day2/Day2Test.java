package org.derbanz.adventofcode.aoc2026.day2;

import org.derbanz.adventofcode.support.DayTest;
import org.junit.jupiter.api.Test;

public class Day2Test extends DayTest {

  @Test
  void test1_part1() {
    new Day2().evaluate(true, false, "test1");
    assertTrue(16);
  }

  @Test
  void test2_part1() {
    new Day2().evaluate(true, false, "test2");
    assertTrue(11);
  }

  @Test
  void test3_part1() {
    new Day2().evaluate(true, false, "test3");
    assertTrue(30);
  }

  @Test
  void test4_part1() {
    new Day2().evaluate(true, false, "test4");
    assertTrue(35);
  }

  @Test
  void test5_part2() {
    new Day2().evaluate(false, true, "test5");
    assertTrue(32);
  }

  @Test
  void test6_part2() {
    new Day2().evaluate(false, true, "test6");
    assertTrue(33);
  }

  @Test
  void test7_part2() {
    new Day2().evaluate(false, true, "test7");
    assertTrue(55);
  }

  @Test
  void test8_part2() {
    new Day2().evaluate(false, true, "test8");
    assertTrue(103);
  }

}
