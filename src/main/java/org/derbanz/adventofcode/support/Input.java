package org.derbanz.adventofcode.support;

import java.util.ArrayList;
import java.util.List;

public class Input {

  private String rawInputString;
  private List<String> inputByLine = new ArrayList<>();

  public String getRawInputString() {
    return rawInputString;
  }

  public void setRawInputString(String rawInputString) {
    this.rawInputString = rawInputString;
  }

  public List<String> getInputByLine() {
    return inputByLine;
  }

  public void setInputByLine(List<String> inputByLine) {
    this.inputByLine = inputByLine;
  }
}
