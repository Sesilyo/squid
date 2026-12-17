// [FILENAME]: TokenType.java
package com.seth.squid.model;

public class TokenType {
	public enum Type {

	}

	public enum Verb {                   // (flag, min arg, max arg)
		INIT("--init", 1, 1),            // Expects exactly 1 context argument (log, tag, proj)
        SEE("--see", 1, 3),              // Expects min 1 (logs), max 3 (logs + tag + limit)
        CHECK("--check", 1, 1),          // Expects exactly 1 context argument (time, date, datetime)
        VERSION("--version", 0, 0),      // * Requires no further arguments
        COMMANDS("--commands", 0, 0),    // *
        CRUMBS("--crumbs", 0, 0);        // *

		private final String verb;
		private final String flag;
		private final int 	 minArgs;
		private final int 	 maxArgs;

		Verb(String flag, int minArgs, int maxArgs) {
			this.flag 	 = flag;
			this.minArgs = minArgs;
			this.maxArgs = maxArgs;
		}

		public String getFlag()   { return flag;   }
		public int    getMinArg() { return minArg; }
		public int    getMaxArg() { return maxArg; }
	}
}
