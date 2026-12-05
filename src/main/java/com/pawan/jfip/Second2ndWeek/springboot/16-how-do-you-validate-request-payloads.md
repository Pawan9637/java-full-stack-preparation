---------------------------------------------------------------------------------------------
16) How do you validate Request Payloads ?
---------------------------------------------------------------------------------------------

-> In REST APIs, we need to validate incoming request data (Ex: name should not be empty, email should be valid format, age should be positive)

-> Spring Boot provides Bean Validation support using "spring-boot-starter-validation" dependency (uses Hibernate Validator internally)

-> We use validation annotations on DTO/Entity fields:

Ex::

	public class UserDto {

		@NotBlank(message = "Name is required")
		private String name;

		@Email(message = "Invalid email format")
		private String email;

		@Min(value = 18, message = "Age should be at least 18")
		private int age;

		@NotNull(message = "Mobile number is required")
		@Pattern(regexp = "^[0-9]{10}$", message = "Mobile number should be 10 digits")
		private String mobile;
	}

-> In Controller, we use @Valid annotation to trigger validation

Ex::

	@PostMapping
	public ResponseEntity<User> createUser(@Valid @RequestBody UserDto userDto) {
		//if validation fails, MethodArgumentNotValidException will be thrown automatically
		User user = userService.saveUser(userDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(user);
	}

-> If validation fails, Spring throws "MethodArgumentNotValidException"

-> We handle this exception globally using @ControllerAdvice to return a proper structured error response (with field-wise error messages)

Ex (Global handler for validation)::

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {

		Map<String, String> errors = new HashMap<>();

		ex.getBindingResult().getFieldErrors().forEach(error ->
				errors.put(error.getField(), error.getDefaultMessage()));

		return ResponseEntity.badRequest().body(errors);
	}

Common Validation Annotations:

		@NotNull, @NotBlank, @NotEmpty, @Size, @Min, @Max, @Email, @Pattern, @Positive, @Past, @Future

Interview Answer (Short):
"We validate request payloads in Spring Boot using Bean Validation annotations (like @NotBlank, @Email, @Min, @Pattern) on DTO fields, combined with @Valid annotation on the @RequestBody parameter in the controller method. If validation fails, Spring throws MethodArgumentNotValidException, which we handle globally using @ControllerAdvice to return a structured, field-wise error response to the client."
