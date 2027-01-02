// [FILEANME]: Draft.java
package com.seth.squid.model;

import java.util.ArrayList;
import java.util.List;

public class Draft {
    private OwnerRef owner;   // tag or project name
    private final List<String> lines = new ArrayList<>();

    public void start(OwnerRef owner) {
        this.owner = owner;
        this.lines.clear();
    }

    public void addLine(String line) { lines.add(line); }

    public OwnerRef getOwner() { return owner; }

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
