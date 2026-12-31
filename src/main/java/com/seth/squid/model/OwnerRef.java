// [FILENAME]: OwnerRef.java
package com.seth.squid.model;

import java.util.Optional;

public record OwnerRef(OwnerKind kind, String name) {

    // "t_coding" -> TAG / "coding"; empty if the token has no valid prefix
    public static Optional<OwnerRef> parse(String token) {
        for (OwnerKind k : OwnerKind.values()) {
            String p = k.getPrefix();
            if (token.length() > p.length() && token.regionMatches(true, 0, p, 0, p.length())) {
                return Optional.of(new OwnerRef(k, token.substring(p.length())));
            }
        }
        return Optional.empty();
    }

    public String display() {
        return kind.getPrefix() + name;
    }
}
