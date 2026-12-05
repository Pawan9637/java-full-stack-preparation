# 10) What is Role-Based Authorization ?

-> Role-Based Authorization (ALSO CALLED Role-Based Access Control, OR "RBAC") is an AUTHORIZATION STRATEGY WHERE ACCESS to SPECIFIC RESOURCES/ENDPOINTS/ACTIONS is GRANTED/RESTRICTED BASED on the "ROLE" ASSIGNED to an AUTHENTICATED USER (Ex: "ADMIN", "USER", "MANAGER")

-> EACH USER is ASSIGNED ONE or MORE ROLES, and EACH ROLE DETERMINES WHAT the USER is ALLOWED to ACCESS/DO WITHIN the APPLICATION

WAYS to IMPLEMENT Role-Based Authorization in Spring Security:

1) USING URL-BASED RULES in SecurityConfig (FILTER CHAIN LEVEL)

		@Bean
		public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

			http.authorizeHttpRequests(auth -> auth
					.requestMatchers("/api/admin/**").hasRole("ADMIN")            //ONLY "ADMIN" ROLE CAN ACCESS "/api/admin/**"
					.requestMatchers("/api/manager/**").hasAnyRole("ADMIN", "MANAGER")  //"ADMIN" OR "MANAGER" CAN ACCESS
					.requestMatchers("/api/user/**").hasRole("USER")               //ONLY "USER" ROLE
					.requestMatchers("/api/auth/**").permitAll()                    //PUBLICLY ACCESSIBLE, NO ROLE CHECK
					.anyRequest().authenticated());

			return http.build();
		}

2) USING METHOD-LEVEL ANNOTATIONS (MORE GRANULAR CONTROL, AT the SERVICE/Controller METHOD LEVEL)

		-> REQUIRES ENABLING METHOD SECURITY FIRST:

				@Configuration
				@EnableMethodSecurity   //(OLDER VERSIONS USED @EnableGlobalMethodSecurity)
				public class SecurityConfig {
					//...
				}

		-> THEN we CAN USE @PreAuthorize, @PostAuthorize, OR @Secured ANNOTATIONS DIRECTLY on Controller/Service METHODS:

				@RestController
				public class AdminController {

					@PreAuthorize("hasRole('ADMIN')")                  //ONLY EXECUTES IF the CURRENT USER HAS "ADMIN" ROLE
					@DeleteMapping("/api/admin/users/{id}")
					public ResponseEntity<String> deleteUser(@PathVariable Long id) {
						//DELETE LOGIC
						return ResponseEntity.ok("User deleted");
					}

					@PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
					@GetMapping("/api/reports")
					public ResponseEntity<List<Report>> getReports() {
						//RETURN REPORTS
					}
				}

DIFFERENCE BETWEEN "hasRole()" and "hasAuthority()" (a COMMON, SUBTLE INTERVIEW POINT):

		-> hasRole("ADMIN") -> Spring Security INTERNALLY EXPECTS/ADDS a "ROLE_" PREFIX AUTOMATICALLY (so it ACTUALLY CHECKS for "ROLE_ADMIN" UNDERNEATH)

		-> hasAuthority("ROLE_ADMIN") -> CHECKS for the EXACT AUTHORITY STRING, WITHOUT ADDING ANY PREFIX AUTOMATICALLY (we MUST EXPLICITLY INCLUDE "ROLE_" OURSELVES, IF that's HOW we've DEFINED/STORED the AUTHORITY)

		-> THIS DISTINCTION MATTERS WHEN DEFINING/ASSIGNING ROLES to USERS (Ex: in the UserDetailsService IMPLEMENTATION, WE TYPICALLY STORE/RETURN AUTHORITIES PREFIXED WITH "ROLE_", Ex: "ROLE_ADMIN", "ROLE_USER", to BE COMPATIBLE WITH hasRole() CHECKS)

Real-time GUIDANCE: WHICH APPROACH to USE ?

		-> URL-BASED RULES (in SecurityConfig): GOOD for BROAD, COARSE-GRAINED ACCESS CONTROL at the ENDPOINT/URL-PATTERN LEVEL (Ex: "ANYTHING UNDER /api/admin/ REQUIRES ADMIN ROLE")

		-> METHOD-LEVEL ANNOTATIONS (@PreAuthorize): GOOD for MORE GRANULAR, METHOD-SPECIFIC ACCESS CONTROL, ESPECIALLY WHEN the AUTHORIZATION LOGIC is MORE COMPLEX/SPECIFIC than JUST a SIMPLE URL PATTERN MATCH (Ex: "ONLY the USER WHO OWNS THIS RESOURCE, OR an ADMIN, CAN ACCESS/MODIFY it")

		-> MANY REAL-TIME PROJECTS USE a COMBINATION of BOTH APPROACHES

Interview Answer (Short):
"Role-Based Authorization controls access to resources based on roles assigned to an authenticated user, like ADMIN, USER, or MANAGER. We implement it in Spring Security either through URL-based rules in the SecurityConfig filter chain, using methods like hasRole() and hasAnyRole() to restrict access to specific URL patterns, or through more granular method-level annotations like @PreAuthorize on individual controller or service methods, after enabling method security with @EnableMethodSecurity. A subtle but important point is that hasRole('ADMIN') automatically expects a 'ROLE_' prefix internally, checking for 'ROLE_ADMIN', whereas hasAuthority() checks for the exact string without adding any prefix automatically."
