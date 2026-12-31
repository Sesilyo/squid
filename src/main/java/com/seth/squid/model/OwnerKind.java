// [FILENAME]: OwnerKind.java
package com.seth.squid.model;

public enum OwnerKind {
    TAG("t_"),
    PROJECT("p_");

    private final String prefix;

    OwnerKind(String prefix)  { this.prefix = prefix; }

    public String getPrefix() { return prefix; }
}