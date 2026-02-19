package com.kauabiscotto;

public class Main {

    public static void main(String[] args) {

        User userA = new User("Kauã", "Biscotto");
        User userB = new User("Kauã", "Biscotto");
        System.out.println(userA.output());
        System.out.println(userA.output(false));
        System.out.println(userA.toSting());
        System.out.println(userA.equals(userB));

    }
}
