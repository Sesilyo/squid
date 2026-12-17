// [FILENAME]: PromptScanner.java
package com.seth.squid.controller;

import java.util.ArrayList;

import com.seth.squid.model.ArgToken;

public class PromptScanner {
	static ArrayList<String> args = new ArrayList<>();

	public PromptScanner() {

	}

	private void tokenizeArgs(String rawInput) {
		if (rawInput == null || rawInput.isBlank()) {
			return;
		}

		// Clean out previous loop cycles
		args.clear();

		String[] initialTokens = rawInput.split("\\s+");

		// checks if tokens
		for (String token : initialTokens) {
			switch(token) {
				case ArgToken.INIT      -> System.out.println("TODO: '--init' accepts only 1 argument.");
				case ArgToken.SEE       -> System.out.println("TODO: '--see' accepts 3 arguments at max.");
				case ArgToken.CHECK     -> System.out.println("TODO: '--check' accepts only 1 argument.");
				case ArgToken.VERSION   -> System.out.println("TODO: '--version' accepts no argument.");
				case ArgToken.COMMANDS  -> System.out.println("TODO: '--commands' accepts no argument.");
				case ArgToken.CRUMBS    -> System.out.println("TODO: '--crumbs' accepts no argument.");
				default                 -> System.out.println("TODO: unknown '" + token +"' token.");
			}
		}

	}
}
