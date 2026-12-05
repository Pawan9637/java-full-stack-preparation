# 07) How do you implement JWT in Spring Boot ?

-> IMPLEMENTING JWT Authentication in Spring Boot TYPICALLY INVOLVES the FOLLOWING KEY COMPONENTS WORKING TOGETHER:

1) DEPENDENCY SETUP

		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-security</artifactId>
		</dependency>

		<dependency>
			<groupId>io.jsonwebtoken</groupId>
			<artifactId>jjwt-api</artifactId>
			<version>0.11.5</version>
		</dependency>
		<!-- PLUS jjwt-impl AND jjwt-jackson RUNTIME DEPENDENCIES (a POPULAR JWT LIBRARY for Java) -->

2) JwtUtil CLASS (for GENERATING and VALIDATING TOKENS)

		@Component
		public class JwtUtil {

			private String secretKey = "your-secret-key";  //IN REAL PROJECTS, LOAD THIS SECURELY FROM application.properties/ENVIRONMENT VARIABLES, NOT HARDCODED

			public String generateToken(String username, String role) {
				return Jwts.builder()
						.setSubject(username)
						.claim("role", role)
						.setIssuedAt(new Date())
						.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))  //1 HOUR EXPIRY
						.signWith(SignatureAlgorithm.HS256, secretKey)
						.compact();
			}

			public String extractUsername(String token) {
				return Jwts.parser().setSigningKey(secretKey).parseClaimsJws(token).getBody().getSubject();
			}

			public boolean validateToken(String token) {
				try {
					Jwts.parser().setSigningKey(secretKey).parseClaimsJws(token);
					return true;
				} catch (Exception ex) {
					return false;  //INVALID SIGNATURE, EXPIRED TOKEN, MALFORMED TOKEN ETC
				}
			}
		}

3) UserDetailsService IMPLEMENTATION (LOADS USER DETAILS FROM DATABASE, for INITIAL LOGIN VALIDATION)

		@Service
		public class CustomUserDetailsService implements UserDetailsService {

			@Autowired
			private UserRepository userRepository;

			@Override
			public UserDetails loadUserByUsername(String username) {
				User user = userRepository.findByUsername(username)
						.orElseThrow(() -> new UsernameNotFoundException("User not found"));

				return new org.springframework.security.core.userdetails.User(
						user.getUsername(), user.getPassword(),
						List.of(new SimpleGrantedAuthority(user.getRole())));
			}
		}

4) AuthController (LOGIN ENDPOINT - GENERATES the TOKEN)

		@RestController
		@RequestMapping("/api/auth")
		public class AuthController {

			@Autowired
			private AuthenticationManager authenticationManager;

			@Autowired
			private JwtUtil jwtUtil;

			@PostMapping("/login")
			public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {

				Authentication authentication = authenticationManager.authenticate(
						new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

				String token = jwtUtil.generateToken(loginRequest.getUsername(), "USER");  //ROLE FETCHED/DETERMINED APPROPRIATELY

				return ResponseEntity.ok(new LoginResponse(token));
			}
		}

5) JwtAuthenticationFilter (CUSTOM FILTER - VALIDATES TOKEN on EVERY REQUEST)

		(WE'LL COVER "OnceperRequestFilter" in DETAIL in the NEXT QUESTION - THIS is the FILTER CLASS USED HERE)

		public class JwtAuthenticationFilter extends OncePerRequestFilter {

			@Autowired
			private JwtUtil jwtUtil;

			@Override
			protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
					throws ServletException, IOException {

				String authHeader = request.getHeader("Authorization");

				if (authHeader != null && authHeader.startsWith("Bearer ")) {

					String token = authHeader.substring(7);

					if (jwtUtil.validateToken(token)) {

						String username = jwtUtil.extractUsername(token);

						UsernamePasswordAuthenticationToken authToken =
								new UsernamePasswordAuthenticationToken(username, null, Collections.emptyList());

						SecurityContextHolder.getContext().setAuthentication(authToken);  //SETS UP the SECURITY CONTEXT
					}
				}

				chain.doFilter(request, response);  //PASS to NEXT FILTER/Controller
			}
		}

6) SecurityConfig (WIRES EVERYTHING TOGETHER - SECURITY FILTER CHAIN CONFIGURATION)

		@Configuration
		@EnableWebSecurity
		public class SecurityConfig {

			@Autowired
			private JwtAuthenticationFilter jwtAuthFilter;

			@Bean
			public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

				http.csrf(csrf -> csrf.disable())                                 //DISABLE CSRF (TYPICALLY NOT NEEDED for STATELESS JWT-BASED APIs)
						.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))  //IMPORTANT - NO SESSION CREATED
						.authorizeHttpRequests(auth -> auth
								.requestMatchers("/api/auth/**").permitAll()         //LOGIN/REGISTER ENDPOINTS - PUBLICLY ACCESSIBLE
								.anyRequest().authenticated())                        //ALL OTHER ENDPOINTS REQUIRE Authentication
						.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);  //ADD OUR CUSTOM FILTER BEFORE THE DEFAULT ONE

				return http.build();
			}

			@Bean
			public PasswordEncoder passwordEncoder() {
				return new BCryptPasswordEncoder();
			}
		}

SUMMARY of the OVERALL FLOW: LOGIN REQUEST -> AuthenticationManager VALIDATES CREDENTIALS (USING UserDetailsService + PasswordEncoder) -> JwtUtil GENERATES TOKEN -> CLIENT RECEIVES TOKEN -> SUBSEQUENT REQUESTS PASS THROUGH JwtAuthenticationFilter -> TOKEN VALIDATED -> SecurityContext SET -> REQUEST PROCEEDS to Controller

Interview Answer (Short):
"Implementing JWT in Spring Boot involves several key components working together - a JwtUtil class for generating and validating tokens using a library like jjwt, a UserDetailsService implementation to load user details from the database for initial login validation, an AuthController with a login endpoint that authenticates credentials and returns a generated token, a custom JwtAuthenticationFilter extending OncePerRequestFilter that intercepts every request to validate the token and set up the SecurityContext, and a SecurityConfig class that wires everything together by configuring the security filter chain as stateless, permitting the login endpoint publicly, and adding our custom JWT filter before Spring Security's default authentication filter."
