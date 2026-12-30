package Model;

import java.util.regex.Pattern;

/**
 * Central input validation/sanitizing helpers for servlet parameters.
 * Rejects regex-hostile, overlong and script/HTML injection inputs.
 */
public final class InputValidator {

	private static final Pattern SAFE_NAME = Pattern.compile("^[\\p{L}0-9 .'-]{1,80}$");
	private static final Pattern SAFE_USERNAME = Pattern.compile("^[A-Za-z0-9_.-]{3,32}$");
	private static final Pattern SAFE_EMAIL = Pattern.compile("^[\\w.%+-]{1,64}@[\\w.-]{1,190}\\.[A-Za-z]{2,12}$");
	private static final Pattern SAFE_CARD = Pattern.compile("^[0-9 -]{12,19}$");

	public static boolean isSafeName(String value) {
		return value != null && SAFE_NAME.matcher(value.trim()).matches();
	}

	public static boolean isSafeUsername(String value) {
		return value != null && SAFE_USERNAME.matcher(value.trim()).matches();
	}

	public static boolean isSafeEmail(String value) {
		return value != null && value.length() <= 254 && SAFE_EMAIL.matcher(value.trim()).matches();
	}

	public static boolean isSafeCard(String value) {
		return value != null && SAFE_CARD.matcher(value.trim()).matches();
	}

	public static boolean isSafePassword(String value) {
		return value != null && value.length() >= 6 && value.length() <= 128
				&& value.matches("^[A-Za-z0-9!@#$%^&*_.-]+$");
	}

	/** Trims and removes characters that enable HTML/JavaScript injection. */
	public static String sanitizeText(String value, int maxLength) {
		if (value == null) {
			return "";
		}
		String cleaned = value.trim().replaceAll("[<>\"'`\\\\]", "");
		return cleaned.length() > maxLength ? cleaned.substring(0, maxLength) : cleaned;
	}
}
