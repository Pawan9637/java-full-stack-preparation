---------------------------------------------------------------------------------------------
12) How do you create REST APIs in Spring Boot ?
---------------------------------------------------------------------------------------------

-> To create REST APIs in Spring Boot, we use @RestController annotation

-> @RestController = @Controller + @ResponseBody

		(it tells Spring that this class will handle REST requests and method return values should be written directly into HTTP response body as JSON/XML, not as a view name)

-> We use Mapping annotations to map HTTP methods to Java methods:

		@GetMapping     -> for HTTP GET (Read operation)
		@PostMapping    -> for HTTP POST (Create operation)
		@PutMapping     -> for HTTP PUT (Update operation)
		@DeleteMapping  -> for HTTP DELETE (Delete operation)
		@PatchMapping   -> for HTTP PATCH (Partial Update)

Ex::

	@RestController
	@RequestMapping("/api/users")
	public class UserController {

		@Autowired
		private UserService userService;

		@GetMapping
		public List<User> getAllUsers() {
			return userService.getAllUsers();
		}

		@GetMapping("/{id}")
		public User getUserById(@PathVariable Long id) {
			return userService.getUserById(id);
		}

		@PostMapping
		public User createUser(@RequestBody User user) {
			return userService.saveUser(user);
		}

		@PutMapping("/{id}")
		public User updateUser(@PathVariable Long id, @RequestBody User user) {
			return userService.updateUser(id, user);
		}

		@DeleteMapping("/{id}")
		public String deleteUser(@PathVariable Long id) {
			userService.deleteUser(id);
			return "User deleted successfully";
		}
	}

Important Annotations used:

		@PathVariable    -> to read values from URI path (Ex: /users/10 -> id=10)
		@RequestParam    -> to read query parameters (Ex: /users?name=John)
		@RequestBody     -> to read JSON request body and convert into Java object

Interview Answer (Short):
"To create REST APIs in Spring Boot, we use @RestController annotation on the class, and HTTP method specific annotations like @GetMapping, @PostMapping, @PutMapping, @DeleteMapping on the methods. We use @PathVariable to read path parameters, @RequestParam to read query parameters, and @RequestBody to read the JSON request body and convert it into a Java object automatically."
