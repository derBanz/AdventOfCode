package org.derbanz.adventofcode.aoc2026.day1;

import org.derbanz.adventofcode.support.Day;
import org.derbanz.adventofcode.support.Inputs;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day1 extends Day {

  @Override
  protected void evaluatePart1(Inputs input) {
    List<Item> items = getItems(input, true);
    evaluate(items);
  }

  @Override
  protected void evaluatePart2(Inputs input) {
    List<Item> items = getItems(input, false);
    evaluate(items);
  }

  private void evaluate(List<Item> items) {
    List<Item> top3 = items.subList(0, 3);
    //top3.forEach(item -> System.out.printf("Item: %s, count: %s%n", item.itemId, item.count));
    printResult(top3.stream().map(Item::itemId).reduce(1, (a, b) -> a * b).toString());
  }

  private List<Item> getItems(Inputs input, boolean sortDesc) {
    Map<Integer, List<Integer>> groupedMap = input.getInput().getInputByLine().stream().map(Integer::parseInt).collect(Collectors.groupingBy(i -> i));
    Comparator<Item> sort = Comparator.comparing(Item::count);
    if (sortDesc) {
      sort = sort.reversed();
    }
    return groupedMap.entrySet().stream().map(entry -> new Item(entry.getKey(), entry.getValue().size())).sorted(sort).toList();
  }

  private record Item(Integer itemId, int count) {
  }
}
