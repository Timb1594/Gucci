package org.gucci.tasks;

import java.util.List;

public class StreamApi {
    List<String> names = List.of("Ann", "Tim", "Tom");
    List<String> filtered = names.stream()
            .filter(s -> s.startsWith("A"))
            .map(String::toUpperCase)
            .toList();

    public static void main(String[] args) {
        StreamApi obj = new StreamApi();
        System.out.println(obj.names);
        System.out.println(obj.filtered2);

        List<String> words = List.of("apple", "banana", "apple", "orange", "banana", "apple");
      //  words.stream()

    }

    List<String> names1 = List.of("Ann", "Tim", "Tom", "Alice", "Bob", "Andrew");
    List<String> filtered1 = names1.stream()
            .filter(s -> s.startsWith("A"))
            .map(String::toUpperCase)
            .toList();

    List<Integer> numbers = List.of(3, 10, 7, 4, 2, 15, 21, 30);
    int filtered2 = numbers.stream()
            .filter(i -> i%2==0)
            .mapToInt(Integer::intValue)
            .sum();



}
