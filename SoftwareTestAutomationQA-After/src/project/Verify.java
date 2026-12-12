package project;

import java.time.LocalDate;
import java.util.regex.Pattern;

public class Verify {
	
	private static final Pattern PHONE_PATTERN = Pattern.compile("\\d{10}");
	
	private Verify() {}
	
	public static void verifyId(String id) {
		if (id == null || id.length() > 10) {
			throw new IllegalArgumentException("Invalid ID");
		}
	}
	
	public static void verifyDate(LocalDate date) {
		if (date == null || !date.isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("Invalid date");
		}
	}
	
	public static void verifyDescription(String description) {
		if (description == null || description.length() > 50) {
			throw new IllegalArgumentException("Invalid description");
		}
	}
	
	public static void verifyName(String name) {
		if (name == null || name.length() > 20) {
			throw new IllegalArgumentException("Invalid name");
		}
	}
	
	public static void verifyPhone(String phone) {
		if (phone == null || !PHONE_PATTERN.matcher(phone).matches()) {
		    throw new IllegalArgumentException("Phone number must be exactly 10 digits");
		}
	}
	
	public static void verifyAddress(String address) {
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid address");
		}
	}
	
	
}
