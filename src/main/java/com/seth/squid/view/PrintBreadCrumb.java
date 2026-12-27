// [FILENAME]: PrintBreadCrumb.java
package com.seth.squid.view;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.seth.squid.model.BreadCrumb;

public class PrintBreadCrumb {
	final static String DELIMITER = " > ";

	public PrintBreadCrumb() {}

	/*
	 * Formats breadcrumb deque chronologically and with delimiters into a readable UI string.
	 * @param breadCrumb The navigation stack from the BreadCrumb model
	 * @return A formatted path stream string
	 */
	public static String format(BreadCrumb breadCrumb) {
	    List<String> trail = new ArrayList<>(breadCrumb.getBreadCrumb());

		// reverse the list
		Collections.reverse(trail);

		// join the crumbs into a string with the delimiter
		return String.join(DELIMITER, trail);
	}

	// automatic display: only while inside a flow
	public static void showIfInFlow(BreadCrumb breadCrumb) {
	    if (breadCrumb.isInFlow()) System.out.println(format(breadCrumb));
	}

}
