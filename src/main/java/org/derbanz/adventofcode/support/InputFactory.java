package org.derbanz.adventofcode.support;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class InputFactory {

//  public static Input create() {
//    try {
//      InputStream file = new FileOutputStream(ClassB.class.getResource("/packageA/test1.pdf").getPath());
//      if (pdfFile.exists()) {
//        if (Desktop.isDesktopSupported()) {
//          Desktop.getDesktop().open(pdfFile);
//        }
//      }
//      else {
//        //error
//      }
//catch (Exception e) {
//        //error
//      }
//    return new Input();
//  }

  public static String readInput(Class<?> callingClass) {
    try (InputStream input = callingClass.getResourceAsStream("input")) {

      if (input == null) {
        throw new IOException(String.format("Resource for class %s not found: %s", callingClass.getName(), "input"));
      }

      return new String(input.readAllBytes(), StandardCharsets.UTF_8);
    } catch (IOException e) {
      System.out.println("IOException: " + e);
      return null;
    }
  }

  public static List<String> readTestInputs(Class<?> callingClass) {
    List<String> result = new ArrayList<>();
    int count = 0;
    while (++count > 0) {
      String filename = "test" + count;
      try (InputStream input = callingClass.getResourceAsStream(filename)) {

        if (input == null) {
          break;
        }

        result.add(new String(input.readAllBytes(), StandardCharsets.UTF_8));
      } catch (IOException e) {
        System.out.println("IOException: " + e);
        return result;
      }
    }
    return result;
  }
}
