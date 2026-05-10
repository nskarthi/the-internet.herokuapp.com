package com.herokuapp.utils;

import java.net.HttpURLConnection;
import java.net.URL;

public class Utilities {

	public static boolean isTheLinkBroken(String url) {
		boolean linkStatus = false;
		int responseCode = getURLStatus(url);

		if (responseCode != 200)
			linkStatus = true;
		return linkStatus;
	}

	public static int getURLStatus(String url) {
		int responseCode = 0;
		try {
			HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
			connection.setRequestMethod("HEAD");
			connection.connect();
			responseCode = connection.getResponseCode();
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
		return responseCode;
	}

}
