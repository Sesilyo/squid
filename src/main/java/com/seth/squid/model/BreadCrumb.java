// [FILENAME]: BreadCrumb.java
package com.seth.squid.model;

import java.util.ArrayDeque;
import java.util.Deque;

import com.seth.squid.model.Crumbs;

public class BreadCrumb {
	private final Deque<String> crumbs = new ArrayDeque<>();

	public BreadCrumb() {
		this.crumbs.push(Crumbs.ROOT_CRUMB);	// BreadCrumb initializes with Main by default
	}

	/*
	 * Adds a new crumb to the bread crumb
	 *
	 * @param the name of the navigation step to add
	 */
	public void addCrumb(String crumb) {
		this.crumbs.push(crumb);
	}

	/*
	 * Removes the latest crumb from the bread crumb
	 */
	public void removeCrumb() {
		if (this.crumbs.size() > 1) this.crumbs.pop();	// guards the deque so "Main" will never be popped
	}

	public Deque<String> getBreadCrumb() {
		return this.crumbs;
	}

	public boolean isInFlow() {
	    return this.crumbs.size() > 1;  // only the root crumb means no flow is active
	}

	public void reset() {
	    while (this.crumbs.size() > 1) this.crumbs.pop();   // back to root crumb
	}

	public void syncTo(Mode mode) {
	    reset();                // back to the root crumb
		switch (mode) {
		    case COMMAND -> { } // root only
			case WRITING -> {
			    addCrumb(Crumbs.LOGGING_CRUMB);
				addCrumb(Crumbs.WRITE_CRUMB);
			}
			case REVIEW -> {
			    addCrumb(Crumbs.LOGGING_CRUMB);
			    addCrumb(Crumbs.REVIEW_CRUMB);
			}
			case CONFIRM_DISCARD -> {
			    addCrumb(Crumbs.LOGGING_CRUMB);
			    addCrumb(Crumbs.WRITE_CRUMB);
			    addCrumb(Crumbs.DISCARD_CRUMB);
			}
		}
	}

}
