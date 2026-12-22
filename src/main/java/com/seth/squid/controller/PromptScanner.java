// [FILENAME]: PromptScanner.java
package com.seth.squid.controller;

import java.util.Arrays;
import java.util.Lists;
import java.util.Optional;

import com.seth.squid.model.ParsedInput;

public class PromptScanner {
	public Optional<ParsedInput> parse(String rawInput) {
	    // blank input returns an empty `Optional`
	    if (rawInput == null || rawInput.isBlank()) {
			return Optional.empty();
		}

		String[] tokens = rawInput.trim().split("\\s+");
		// `List.copyOf` makes an immutable copy, so nobody downstream can modify the arguments
		List<String> args = List.copyOf(Arrays.asList(tokens).subList(1, token.length));

		// tokens[0]: flag
		// args: all args
		return Optional.of(new ParsedInput(tokens[0], args));
	}
}
