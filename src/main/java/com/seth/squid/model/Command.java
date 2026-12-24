// [FILENAME]: Command.java
package com.seth.squid.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public enum Command {                                        // (flag, min arg, max arg)
	INIT("--init", 1, 1),            // Expects exactly 1 context argument (log, tag, proj)
	NEW("--see", 1, 3),              // Expects min 1 (logs), max 3 (logs + tag + limit)
    SHOW("--see", 1, 3),             // Expects min 1 (logs), max 3 (logs + tag + limit)
    CHECK("--check", 1, 1),          // Expects exactly 1 context argument (time, date, datetime)
    VERSION("--version", 0, 0),      // * Requires no further arguments
    COMMANDS("--commands", 0, 1),    // Optional command: curr-flow
    CRUMBS("--crumbs", 0, 0);        // *


	// fields
	// static field
	private static final Map<String, Command> BY_FLAG = new HashMap<>();
	// instance fields
	private final String flag;
	private final int 	 minArgs;
	private final int 	 maxArgs;

	// enum constructor
	Command(String flag, int minArgs, int maxArgs) {
		this.flag 	 = flag;
		this.minArgs = minArgs;
		this.maxArgs = maxArgs;
	}

	// connected to BY_FLAG map
	static {
	    // `values()` grab all Command enum
		// for each Command, write a new entry to BY_FLAG
	    for (Command c : values()) BY_FLAG.put(c.flag, c);
	}

	// getters
	public String getFlag()   { return flag;    }
	public int    getMinArg() { return minArgs; }
	public int    getMaxArg() { return maxArgs; }

	// `Optional` forces the caller to handle an unknown flag.
	// - instead of handing back raw `Command` or `null`, hands back a "lookup result box"
	//   - the box either holds the matching `Command` or is marked empty
	public static Optional<Command> fromFlag(String flag) {
	    // gets flag from BY_FLAG map
	    return Optional.ofNullable(BY_FLAG.get(flag));
	}
}
