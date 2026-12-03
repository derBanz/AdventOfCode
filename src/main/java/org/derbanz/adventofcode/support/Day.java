package org.derbanz.adventofcode.support;

import java.util.Arrays;

public abstract class Day {

  protected abstract void evaluatePart1(Input input);

  protected abstract void evaluatePart2(Input input);

  protected void printResult(String result) {
    String className = this.getClass().getName();
    String[] packages = className.split("\\.");
    int size = packages.length;
    System.out.printf("Result for %s of %s: %s%n", packages[size - 1], packages[size - 3], result);
  }

  public void evaluate(boolean test) {
    String inputString = InputFactory.read(this.getClass(), test ? "test" : "input");
    Input input = mapToInput(inputString);
    evaluatePart1(input);
    evaluatePart2(input);
  }

  public void evaluate() {
    evaluate(false);
  }

  private Input mapToInput(String input) {
    Input result = new Input();
    result.setRawInputString(input);
    result.setInputByLine(Arrays.stream(input.split("\r\n")).toList());
    return result;
  }
}
