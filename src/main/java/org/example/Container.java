package org.example;
class Container<T, U> {
    private T first;
    private U second;

    public void addFirst(T first) {
        this.first = first;
    }

    public void addSecond(U second) {
        this.second = second;
    }

    public T getFirst() {
        return first;
    }

    public U getSecond() {
        return second;
    }

    public Container<U, T> swap() {
        Container<U, T> newContainer = new Container<>();
        newContainer.addFirst(second);
        newContainer.addSecond(first);
        return newContainer;
    }
}
