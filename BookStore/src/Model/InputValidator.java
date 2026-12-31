package Model;

import java.util.regex.Pattern;

/** Server-side checks for the registration form and existing login credentials. */
public final class InputValidator {
	private static final Pattern SAFE_NAME = Pattern.compile("[\\p{L}0-9 .'-]{1,45}");
	private static final Pattern SAFE_USERNAME = Pattern.compile("[A-Za-z0-9_.-]{1,20}");
	private static final Pattern SAFE_EMAIL = Pattern.compile("[\\w.%+-]+@[\\w.-]+\\.[A-Za-z]{2,}");
	private static final Pattern SAFE_CARD = Pattern.compile("[0-9 -]{12,19}");
	private static final Pattern SAFE_TEXT = Pattern.compile("[^\\p{Cntrl}<>\"]+");

	private InputValidator() {}

	public static boolean isSafeName(String value) {
		return value != null && value.length() <= 45 && SAFE_NAME.matcher(value.trim()).matches();
	}

	public static boolean isSafeUsername(String value) {
		return value != null && SAFE_USERNAME.matcher(value).matches();
	}

	public static boolean isSafeEmail(String value) {
		return value != null && value.length() <= 45 && SAFE_EMAIL.matcher(value.trim()).matches();
	}

	public static boolean isSafeCard(String value) {
		return value != null && SAFE_CARD.matcher(value).matches()
				&& normalizeCard(value).matches("[0-9]{12,16}");
	}

	public static String normalizeCard(String value) {
		return value.replace(" ", "").replace("-", "");
	}

	// Existing accounts may predate the registration form's six-character minimum.
	public static boolean isSafePassword(String value) {
		return value != null && !value.isEmpty() && value.length() <= 20
				&& value.chars().noneMatch(Character::isISOControl);
	}

	public static boolean isSafeText(String value, int maxLength) {
		return value != null && value.length() <= maxLength && !value.trim().isEmpty()
				&& SAFE_TEXT.matcher(value).matches();
	}
}
