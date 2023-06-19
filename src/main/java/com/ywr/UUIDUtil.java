package com.ywr;

import java.util.UUID;

public class UUIDUtil {

	private UUIDUtil() {
		throw new IllegalStateException("Utility class");
	}

	public static String getUUID() {
		return UUID.randomUUID().toString().replace("-", "");
	}


}
