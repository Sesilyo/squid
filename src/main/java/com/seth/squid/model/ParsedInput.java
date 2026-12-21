// [FILENAME]: ParsedInput.java

package com.seth.squid.model;

import java.util.List;

// a `record` auto-generates:
// - constructor    : new ParsedInput(flag, args)
// - accessors      : flag(), args()
// - equals(Object) : true if both records have equal flag and args
// - hashCode       : consistent with equals
// - toString       : e.g. ParsedInput[flag=--see, args=[logs, CODING, 5]]
public record ParsedInput(String flag, List<String> args) {}
