# 23) Date and Time API in Java 8

-> Java 8 introduced a COMPLETELY NEW Date and Time API (java.time package) to REPLACE the OLD, problematic java.util.Date and java.util.Calendar classes

Problems with the OLD Date/Time API:

		1) NOT THREAD-SAFE (Date/Calendar objects were MUTABLE)
		2) POOR DESIGN - Date represented BOTH date AND time, confusing API
		3) MONTHS were ZERO-indexed (0 = January) - unintuitive
		4) NO proper timezone handling
		5) INCONSISTENT API between Date, Calendar, SimpleDateFormat

Key Classes in the NEW Java 8 Date/Time API:

1) LocalDate

		-> Represents DATE ONLY (year, month, day) - NO time, NO timezone
		-> IMMUTABLE and thread-safe

		Ex::
			LocalDate today = LocalDate.now();
			LocalDate birthday = LocalDate.of(1990, Month.JANUARY, 15);
			LocalDate parsed = LocalDate.parse("2023-12-25");

2) LocalTime

		-> Represents TIME ONLY (hour, minute, second, nanosecond) - NO date, NO timezone
		-> IMMUTABLE and thread-safe

		Ex::
			LocalTime now = LocalTime.now();
			LocalTime meeting = LocalTime.of(14, 30);  //2:30 PM
			LocalTime parsed = LocalTime.parse("14:30:00");

3) LocalDateTime

		-> Represents BOTH date AND time - NO timezone
		-> IMMUTABLE and thread-safe

		Ex::
			LocalDateTime now = LocalDateTime.now();
			LocalDateTime event = LocalDateTime.of(2023, 12, 25, 14, 30);

4) ZonedDateTime

		-> Represents date AND time WITH timezone information
		-> IMMUTABLE and thread-safe

		Ex::
			ZonedDateTime now = ZonedDateTime.now();
			ZonedDateTime utc = ZonedDateTime.now(ZoneId.of("UTC"));
			ZonedDateTime newYork = ZonedDateTime.now(ZoneId.of("America/New_York"));

5) Period

		-> Represents a DATE-based amount of time (years, months, days)

		Ex::
			Period period = Period.between(LocalDate.of(2020, 1, 1), LocalDate.now());
			System.out.println(period.getYears() + " years, " + period.getMonths() + " months");

6) Duration

		-> Represents a TIME-based amount of time (hours, minutes, seconds, nanoseconds)

		Ex::
			Duration duration = Duration.between(LocalTime.of(9, 0), LocalTime.of(17, 30));
			System.out.println(duration.toHours() + " hours");

7) Instant

		-> Represents a specific point in time (milliseconds since epoch) - timezone-independent

		Ex::
			Instant now = Instant.now();
			Instant timestamp = Instant.parse("2023-12-25T10:15:30.00Z");

Key Advantages of the NEW API:

		1) IMMUTABLE and THREAD-SAFE
		2) CLEAR separation between date, time, and timezone concepts
		3) INTUITIVE API (months are 1-indexed)
		4) BUILT-IN timezone support
		5) FLUENT API design (chaining methods)
		6) BETTER parsing and formatting with DateTimeFormatter

Interview Answer (Short):
"Java 8 introduced a completely new Date and Time API in the java.time package to replace the old, problematic Date and Calendar classes. The new API is immutable, thread-safe, and has clear separation between LocalDate (date only), LocalTime (time only), LocalDateTime (date and time), and ZonedDateTime (with timezone). It also includes Period for date-based amounts and Duration for time-based amounts, with a fluent, intuitive API where months are 1-indexed and timezone handling is built-in, making it much easier to work with dates and times correctly and safely."
