---------------------------------------------------------------------------------------------
14) How do you handle Exceptions in Spring Boot ?
---------------------------------------------------------------------------------------------

-> In real-time REST APIs, exceptions can occur due to many reasons:

		1) Resource not found (Ex: User with given ID doesn't exist)
		2) Validation failure (Ex: Invalid email format)
		3) Database errors
		4) Business logic violations

-> If we don't handle exceptions properly, Spring Boot will return a default, generic error response (which is not informative for API consumers, and exposes internal stack trace - security risk)

-> Spring Boot provides multiple ways to handle exceptions:

1) Try-Catch inside Controller/Service methods

		-> Basic approach, but leads to duplicate exception handling code everywhere

2) @ExceptionHandler

		-> Handles exception within the SAME controller class only

3) @ControllerAdvice / @RestControllerAdvice + @ExceptionHandler

		-> GLOBAL exception handling - handles exceptions across ALL controllers in one place (recommended approach)

Ex (Custom Exception)::

	public class UserNotFoundException extends RuntimeException {
		public UserNotFoundException(String message) {
			super(message);
		}
	}

Ex (Throwing custom exception in Service)::

	public User getUserById(Long id) {
		return userRepository.findById(id)
				.orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
	}

Note: We will see @ControllerAdvice and @ExceptionHandler in detail in the next question

Interview Answer (Short):
"In Spring Boot, we handle exceptions using @ExceptionHandler for controller-specific handling, and @ControllerAdvice/@RestControllerAdvice combined with @ExceptionHandler for Global Exception Handling across all controllers. We typically create custom exception classes (extending RuntimeException) for business-specific error scenarios, and return a proper, structured error response instead of letting Spring Boot's default error response (which exposes stack trace) go to the client."
