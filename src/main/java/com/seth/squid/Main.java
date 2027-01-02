// [FILENAME]: Main.java
package com.seth.squid;

import java.sql.SQLException;
import java.util.Optional;

import com.seth.squid.dao.LogDAO;
import com.seth.squid.controller.AppController;
import com.seth.squid.model.OwnerRef;
import com.seth.squid.dao.Database;


public class Main {

	/*
	 * Entry point of the application
	 *
	 */
	public static void main(String[] args) {
		run();
	}

	/*
	 * Calls an access to AppController via AppController's run() method
	 *
	 */
	private static void run() {
		try {
		    Database.init();
		} catch (IllegalStateException e) {
		    System.err.println(e.getMessage());
			return;
		}
		new AppController(new LogDAO()).run();
	}
}
