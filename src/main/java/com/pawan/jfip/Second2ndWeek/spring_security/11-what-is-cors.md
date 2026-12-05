# 11) What is CORS ?

-> CORS STANDS for Cross-Origin Resource Sharing

-> CORS is a SECURITY FEATURE IMPLEMENTED by WEB BROWSERS (NOT by the SERVER ITSELF) that RESTRICTS WEB PAGES FROM MAKING REQUESTS to a DIFFERENT "ORIGIN" (DOMAIN, PROTOCOL, or PORT) THAN the ONE that SERVED the WEB PAGE - UNLESS the SERVER EXPLICITLY ALLOWS it

-> THIS RESTRICTION is BASED on the BROWSER's "SAME-ORIGIN POLICY" -> a SECURITY MECHANISM that PREVENTS MALICIOUS WEBSITES from MAKING UNAUTHORIZED REQUESTS to OTHER DOMAINS on BEHALF of an UNSUSPECTING USER (Ex: PREVENTING a MALICIOUS SITE FROM SECRETLY MAKING REQUESTS to YOUR BANK's WEBSITE USING YOUR LOGGED-IN SESSION/COOKIES)

WHAT COUNTS as a "DIFFERENT ORIGIN" ? -> an ORIGIN is DEFINED by the COMBINATION of: PROTOCOL (http/https) + DOMAIN + PORT

		Ex:: "https://myapp.com" and "https://api.myapp.com" -> DIFFERENT ORIGINS (DIFFERENT SUBDOMAIN)
		Ex:: "https://myapp.com" and "http://myapp.com" -> DIFFERENT ORIGINS (DIFFERENT PROTOCOL)
		Ex:: "https://myapp.com:8080" and "https://myapp.com:9090" -> DIFFERENT ORIGINS (DIFFERENT PORT)

Why does THIS MATTER in REAL-TIME PROJECTS ? (COMMON REAL-WORLD SCENARIO)

		-> MOST MODERN APPLICATIONS HAVE a SEPARATE FRONTEND (Ex: a REACT/ANGULAR APP RUNNING on "http://localhost:3000" DURING DEVELOPMENT, OR HOSTED on "https://myapp.com" in PRODUCTION) and a SEPARATE BACKEND REST API (Ex: a Spring Boot APPLICATION RUNNING on "http://localhost:8080", OR HOSTED on "https://api.myapp.com")

		-> SINCE THESE are DIFFERENT "ORIGINS", WHEN the FRONTEND TRIES to MAKE an API CALL to the BACKEND, the BROWSER will BLOCK the RESPONSE BY DEFAULT (EVEN THOUGH the SERVER MIGHT have ACTUALLY PROCESSED the REQUEST SUCCESSFULLY) -> UNLESS the BACKEND SERVER EXPLICITLY SENDS BACK SPECIFIC "CORS HEADERS" TELLING the BROWSER "THIS SPECIFIC ORIGIN is ALLOWED to ACCESS MY RESOURCES"

HOW to ENABLE/CONFIGURE CORS in Spring Boot:

1) USING @CrossOrigin ANNOTATION (SIMPLEST, CONTROLLER/METHOD-LEVEL APPROACH)

		@RestController
		@CrossOrigin(origins = "http://localhost:3000")          //ALLOWS ONLY THIS SPECIFIC ORIGIN for ALL ENDPOINTS in THIS Controller
		public class UserController {

			@GetMapping("/api/users")
			public List<User> getUsers() {
				//...
			}
		}

2) GLOBAL CORS CONFIGURATION (RECOMMENDED for APPLICATION-WIDE CORS RULES)

		@Configuration
		public class CorsConfig {

			@Bean
			public WebMvcConfigurer corsConfigurer() {
				return new WebMvcConfigurer() {
					@Override
					public void addCorsMappings(CorsRegistry registry) {
						registry.addMapping("/api/**")                              //APPLY to ALL ENDPOINTS UNDER /api/
								.allowedOrigins("http://localhost:3000", "https://myapp.com")  //SPECIFY ALLOWED ORIGINS
								.allowedMethods("GET", "POST", "PUT", "DELETE")        //SPECIFY ALLOWED HTTP METHODS
								.allowedHeaders("*")                                    //ALLOW ALL HEADERS
								.allowCredentials(true);                                //ALLOW COOKIES/Authorization HEADERS to be SENT
					}
				};
			}
		}

3) CONFIGURING CORS WITHIN Spring Security's SecurityFilterChain (NEEDED IF Spring Security is ALSO IN-PLAY, SINCE Spring Security's FILTER CHAIN PROCESSES REQUESTS BEFORE STANDARD Spring MVC CORS CONFIG, in CERTAIN SCENARIOS)

		http.cors(cors -> cors.configurationSource(corsConfigurationSource()));

IMPORTANT REAL-TIME PRACTICE: AVOID USING "allowedOrigins('*')" (WILDCARD, ALLOWING ALL ORIGINS) in PRODUCTION, ESPECIALLY WHEN COMBINED WITH "allowCredentials(true)" -> THIS COMBINATION is GENERALLY DISALLOWED/INSECURE (BROWSERS THEMSELVES OFTEN BLOCK THIS COMBINATION) -> ALWAYS EXPLICITLY SPECIFY the EXACT, TRUSTED FRONTEND ORIGIN(S) in PRODUCTION CONFIGURATIONS

Interview Answer (Short):
"CORS (Cross-Origin Resource Sharing) is a browser security feature that restricts web pages from making requests to a different origin (different domain, protocol, or port) than the one that served the page, based on the browser's Same-Origin Policy. This commonly matters in real projects where the frontend and backend run on different origins - the browser will block the response unless the backend explicitly sends CORS headers allowing that specific origin. In Spring Boot, we configure CORS either using the @CrossOrigin annotation at the controller level, or more commonly through a global CorsConfigurer bean specifying allowed origins, methods, and headers - and importantly, we should avoid using a wildcard for allowed origins in production, especially when credentials are involved."
