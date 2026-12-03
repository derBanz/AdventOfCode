package org.derbanz.adventofcode.support;

import java.util.Arrays;

public abstract class Day {

  protected abstract void evaluatePart1(Inputs inputs);

  protected abstract void evaluatePart2(Inputs inputs);

  protected void printResult(String result) {
    String className = this.getClass().getName();
    String[] packages = className.split("\\.");
    int size = packages.length;
    System.out.printf("Result for %s of %s: %s%n", packages[size - 1], packages[size - 3], result);
  }

  public void evaluate(boolean test) {
    Inputs inputs = new Inputs();
    inputs.setInput(mapToInput(InputFactory.readInput(this.getClass())));
    inputs.setTestInputs(InputFactory.readTestInputs(this.getClass()).stream().map(this::mapToInput).toList());
    evaluatePart1(inputs);
    evaluatePart2(inputs);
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
