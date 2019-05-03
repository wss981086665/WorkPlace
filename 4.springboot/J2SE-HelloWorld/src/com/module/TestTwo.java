package com.module;

public class TestTwo extends Deractor{

    public TestTwo(ModuleTest c) {
        super(c);
    }

    @Override
    public String add(String a, String b) {
        return "答案: " + component.add(a,b);
    }

}
