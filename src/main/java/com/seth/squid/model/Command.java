// [FILENAME]: Command.java
package com.seth.squid.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public enum Command {                                        // (flag, min arg, max arg)
    INIT("--init", 1, 1, "<tag or project> :s", "Start writing a log"),
    SHOW("--show", 1, 3, "tags | projs | logs [<tag or project> [<n>]]", "List tags or projects, or print logs"),
    NEW("--new", 2, 2, "tag | proj <name>", "Create a tag or project"),
    CHECK("--check", 1, 1, "time | date | datetime", "Print the current time, date, or both"),
    VERSION("--version", 0, 0, "", "Print the Squid version"),
    COMMANDS("--commands", 0, 1, "[curr-flow]", "List commands, or the inputs valid now"),
    CRUMBS("--crumbs", 0, 0, "", "Print the breadcrumb trail");

    // fields
	// static field
	private static final Map<String, Command> BY_FLAG = new HashMap<>();
	// instance fields
	private final String flag;
	private final int 	 minArgs;
	private final int 	 maxArgs;
	private final String usage;
	private final String purpose;

	// enum constructor
	Command(String flag, int minArgs, int maxArgs, String usage, String purpose) {
		this.flag 	 = flag;
		this.minArgs = minArgs;
		this.maxArgs = maxArgs;
		this.usage   = usage;
		this.purpose = purpose;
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
	public String getUsage()   { return usage;    }
	public String getPurpose()   { return purpose;    }



	// `Optional` forces the caller to handle an unknown flag.
	// - instead of handing back raw `Command` or `null`, hands back a "lookup result box"
	//   - the box either holds the matching `Command` or is marked empty
	public static Optional<Command> fromFlag(String flag) {
	    // gets flag from BY_FLAG map
	    return Optional.ofNullable(BY_FLAG.get(flag));
	}
}
