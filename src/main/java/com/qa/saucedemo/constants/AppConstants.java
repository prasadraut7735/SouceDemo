package com.qa.saucedemo.constants;

import java.util.Arrays;
import java.util.List;

public class AppConstants {
	public static final List<String> EXPECTED_TEST_USERNAME = List.of("Accepted usernames are:",
																	  "standard_user",
																	  "locked_out_user",
																	  "problem_user",
																	  "performance_glitch_user",
																	  "error_user",
																	  "visual_user");
	public static final List<String> EXPECTED_TEST_PASSWORD = Arrays.asList("Password for all users:",
																	  		"secret_sauce");
}
