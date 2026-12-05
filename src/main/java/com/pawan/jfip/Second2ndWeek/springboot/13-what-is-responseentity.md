---------------------------------------------------------------------------------------------
13) What is ResponseEntity ?
---------------------------------------------------------------------------------------------

-> ResponseEntity is a class in Spring which represents the WHOLE HTTP Response

		(Status Code + Headers + Body)

-> Normally, when we return an object directly from a @RestController method, Spring Boot just converts it to JSON and sends it with default status code 200 OK

-> But in real-time, we often need to control:

		1) HTTP Status Code (200, 201, 404, 400, 500 etc)
		2) Custom Headers
		3) Response Body

-> ResponseEntity allows us to control all 3

Ex::

	@GetMapping("/{id}")
	public ResponseEntity<User> getUserById(@PathVariable Long id) {

		User user = userService.getUserById(id);

		if (user == null) {
			return ResponseEntity.notFound().build(); //404
		}

		return ResponseEntity.ok(user); //200 with body
	}

	@PostMapping
	public ResponseEntity<User> createUser(@RequestBody User user) {

		User savedUser = userService.saveUser(user);

		return ResponseEntity.status(HttpStatus.CREATED).body(savedUser); //201
	}

Note: Using ResponseEntity is considered a best practice for REST API development because it gives us full control over the HTTP response, which helps the client (frontend/consumer) handle different scenarios properly (success, not found, validation error etc)

Interview Answer (Short):
"ResponseEntity is a class that represents the complete HTTP response - status code, headers and body. It allows us to explicitly control what HTTP status code to send (200, 201, 404, etc) along with the response body, instead of Spring Boot always defaulting to 200 OK - which is important for building proper REST APIs."
