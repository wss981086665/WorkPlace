package com.module;

public class TestOne extends Deractor {

    public TestOne(ModuleTest c) {
        super(c);
    }

    @Override
    public String add(String a, String b) {
        return "\"" + component.add(a,b) + "\"";
    }

}
