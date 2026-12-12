package com.demowebshop.qa.utilities;

import java.util.Date;

public class DateUtility {

	public static String getCurrentDate() {
		Date d = new Date();
		return d.toString().replace(":", "_");
	}
}
