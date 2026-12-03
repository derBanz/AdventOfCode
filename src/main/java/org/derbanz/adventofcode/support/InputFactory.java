package org.derbanz.adventofcode.support;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class InputFactory {

//  public static Input create() {
//    try {
//      InputStream file = new FileOutputStream(ClassB.class.getResource("/packageA/test.pdf").getPath());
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

  public static String read(Class<?> callingClass, String filename) {
    try (InputStream input = callingClass.getResourceAsStream(filename)) {

      if (input == null) {
        throw new IOException(String.format("Resource for class %s not found: %s", callingClass.getName(), filename));
      }

      return new String(input.readAllBytes(), StandardCharsets.UTF_8);
    } catch (IOException e) {
      System.out.println("IOException: " + e);
      return null;
    }
  }
}
