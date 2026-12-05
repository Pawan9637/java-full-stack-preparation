---------------------------------------------------------------------------------------------
15) What is @ControllerAdvice and @ExceptionHandler ?
---------------------------------------------------------------------------------------------

@ExceptionHandler

	-> Method level annotation
	-> Used to handle a SPECIFIC exception type within a controller
	-> If defined inside a Controller class, it handles exceptions only for that controller

	Ex::

		@RestController
		public class UserController {

			@GetMapping("/users/{id}")
			public User getUser(@PathVariable Long id) {
				return userService.getUserById(id);
			}

			@ExceptionHandler(UserNotFoundException.class)
			public ResponseEntity<String> handleUserNotFound(UserNotFoundException ex) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
			}
		}

@ControllerAdvice / @RestControllerAdvice

	-> Class level annotation
	-> Used to handle exceptions GLOBALLY across ALL controllers in the application
	-> Combined with @ExceptionHandler methods inside it

	Ex::

		@RestControllerAdvice
		public class GlobalExceptionHandler {

			@ExceptionHandler(UserNotFoundException.class)
			public ResponseEntity<ErrorResponse> handleUserNotFound(UserNotFoundException ex) {

				ErrorResponse error = new ErrorResponse("USER_NOT_FOUND", ex.getMessage());
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
			}

			@ExceptionHandler(Exception.class)
			public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {

				ErrorResponse error = new ErrorResponse("INTERNAL_ERROR", "Something went wrong");
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
			}
		}

Note: @RestControllerAdvice = @ControllerAdvice + @ResponseBody (used specifically for REST APIs, so the response is written directly as JSON)

-> Using @ControllerAdvice, we write exception handling logic ONCE, and it applies to ALL controllers in the application (avoids code duplication, follows DRY principle)

Interview Answer (Short):
"@ExceptionHandler is used to handle a specific exception within a single controller, whereas @ControllerAdvice (or @RestControllerAdvice for REST APIs) is a class-level annotation used to define Global Exception Handling logic that applies across all controllers in the application. We typically combine @RestControllerAdvice with multiple @ExceptionHandler methods to handle different exception types and return consistent, structured error responses."
