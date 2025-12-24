package org.example;
public class Main {
    public static void main(String[] args) {
        Container<Integer, String> container = new Container<>();

        container.addFirst(100);
        container.addSecond("Hello");

        System.out.println("قبل از swap:");
        System.out.println("First: " + container.getFirst());
        System.out.println("Second: " + container.getSecond());

        Container<String, Integer> swapped = container.swap();

        System.out.println("بعد از swap:");
        System.out.println("First: " + swapped.getFirst());
        System.out.println("Second: " + swapped.getSecond());
    }
}
