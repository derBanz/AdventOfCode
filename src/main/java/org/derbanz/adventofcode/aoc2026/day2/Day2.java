package org.derbanz.adventofcode.aoc2026.day2;

import org.derbanz.adventofcode.support.Day;
import org.derbanz.adventofcode.support.Input;
import org.derbanz.adventofcode.support.Inputs;

import java.util.Comparator;
import java.util.List;

public class Day2 extends Day {

  private static List<Character> PATTERN = List.of('r', 'o', 'y', 'g', 'b', 'v');
  private static char INITIAL_POSITION = 'r';

  @Override
  protected void evaluatePart1(Inputs inputs) {
//    inputs.getTestInputs().forEach(this::evaluatePart1);
    evaluatePart1(inputs.getInput());
  }

  @Override
  protected void evaluatePart2(Inputs inputs) {
//    inputs.getTestInputs().forEach(this::evaluatePart2);
    evaluatePart2(inputs.getInput());
  }

  private void evaluatePart1(Input input) {
    List<Character> inputChars = input.getRawInputString().chars().mapToObj(e -> (char) e).toList();
    evaluate(inputChars);
  }

  private void evaluatePart2(Input input) {
    List<Character> inputChars = input.getRawInputString().chars().mapToObj(e -> (char) e)
                                   .sorted(Comparator.comparing(c -> getDistance(INITIAL_POSITION, (Character) c)).reversed()).toList();
    evaluate(inputChars);
  }

  private void evaluate(List<Character> inputChars) {
    int distance = 0;
    for (int i = 0; i < inputChars.size(); i++) {
      distance += getDistance(i == 0 ? INITIAL_POSITION : inputChars.get(i - 1), inputChars.get(i));
    }
    printResult((String.valueOf(distance)));
  }

  private int getDistance(char a, char b) {
    int d = PATTERN.indexOf(b) - PATTERN.indexOf(a);
    if (d <= 0) {
      d += PATTERN.size();
    }
    return d;
  }
}
