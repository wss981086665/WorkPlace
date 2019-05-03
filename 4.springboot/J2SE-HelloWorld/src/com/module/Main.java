package com.module;

public class Main {

    public static void main(String[] args) {

        ModuleTest test = new TestTwo(
                new TestOne(
                        new Body()));
        String result = test.add("Hello","World!");

        System.out.println(result);

    }

}
