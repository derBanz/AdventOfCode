package org.derbanz.adventofcode.support;

import java.util.ArrayList;
import java.util.List;

public class Inputs {

  private Input input;
  private List<Input> testInputs = new ArrayList<>();

  public Input getInput() {
    return input;
  }

  public void setInput(Input input) {
    this.input = input;
  }

  public List<Input> getTestInputs() {
    return testInputs;
  }

  public void setTestInputs(List<Input> testInputs) {
    this.testInputs = testInputs;
  }
}
