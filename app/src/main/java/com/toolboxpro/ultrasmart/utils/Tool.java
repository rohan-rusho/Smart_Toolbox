package com.toolboxpro.ultrasmart.utils;

public class Tool {
    private final String name;
    private final int icon;

    public Tool(String name, int icon) {
        this.name = name;
        this.icon = icon;
    }

    public String getName() {
        return name;
    }

    public int getIcon() {
        return icon;
    }
}