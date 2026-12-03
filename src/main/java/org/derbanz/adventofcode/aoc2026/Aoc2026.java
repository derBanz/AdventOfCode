package org.derbanz.adventofcode.aoc2026;


import org.derbanz.adventofcode.aoc2026.day1.Day1;
import org.derbanz.adventofcode.aoc2026.day2.Day2;
import org.derbanz.adventofcode.support.Day;

import java.util.List;

public class Aoc2026 {

  public static void main(String[] args) {
    List<Day> days = List.of(
      new Day1(),
      new Day2()
    );
    days.forEach(Day::evaluate);
  }
}
