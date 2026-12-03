package org.derbanz.adventofcode.support;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class InputFactory {

  public static String INPUT_FILE = "input";


  public static String readInput(Class<?> callingClass, String fileName) {
    try (InputStream input = callingClass.getResourceAsStream(fileName)) {

      if (input == null) {
        throw new IOException(String.format("Resource for class %s not found: %s", callingClass.getName(), fileName));
      }

      return new String(input.readAllBytes(), StandardCharsets.UTF_8);
    } catch (IOException e) {
      System.out.println("IOException: " + e);
      return null;
    }
  }
}
