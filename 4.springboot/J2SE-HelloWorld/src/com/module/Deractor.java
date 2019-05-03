package com.module;

public abstract class Deractor implements ModuleTest {

    ModuleTest component;

    public Deractor(ModuleTest moduleTest) {
        this.component = moduleTest;
    }

}
