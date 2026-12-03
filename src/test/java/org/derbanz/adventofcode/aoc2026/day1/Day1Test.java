package org.derbanz.adventofcode.aoc2026.day1;

import org.derbanz.adventofcode.support.DayTest;
import org.junit.jupiter.api.Test;

public class Day1Test extends DayTest {

  @Test
  void test_part1() {
    new Day1().evaluate(true, false, "test");
    assertTrue(186276);
  }

  @Test
  void test_part2() {
    new Day1().evaluate(false, true, "test");
    assertTrue(193050);
  }

}
