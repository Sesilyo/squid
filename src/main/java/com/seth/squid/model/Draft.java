// [FILEANME]: Draft.java
package com.seth.squid.model;

import java.util.ArrayList;
import java.util.List;

public class Draft {
    private String owner;   // tag or project name
    private final List<String> lines = new ArrayList<>();

    public void start(String owner) {
        this.owner = owner;
        this.lines.clear();
    }

    public void addLine(String line) { lines.add(line); }

    public String getOwner() { return owner; }

    public boolean hasContent() {
        return lines.stream().anyMatch(l -> !l.isBlank());
    }


    // what the review shows
    public String text() {
        return String.join("\n", lines).strip();
    }

    public void clear() {
        owner = null;
        lines.clear();
    }
}
