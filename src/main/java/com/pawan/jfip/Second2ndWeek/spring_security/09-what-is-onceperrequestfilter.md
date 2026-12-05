# 09) What is OncePerRequestFilter ?

-> OncePerRequestFilter is an ABSTRACT CLASS PROVIDED by Spring (org.springframework.web.filter.OncePerRequestFilter) that ENSURES a FILTER's CORE LOGIC (THE doFilterInternal() METHOD) is EXECUTED ONLY ONCE PER REQUEST, REGARDLESS of HOW MANY TIMES the REQUEST is DISPATCHED/FORWARDED INTERNALLY WITHIN the SAME REQUEST LIFECYCLE (Ex: in SCENARIOS INVOLVING REQUEST FORWARDING, ERROR DISPATCHING, OR ASYNC REQUEST PROCESSING, a REGULAR Servlet Filter's doFilter() METHOD COULD POTENTIALLY be INVOKED MULTIPLE TIMES for the SAME ORIGINAL REQUEST)

Why is THIS GUARANTEE IMPORTANT, SPECIFICALLY for JWT Authentication FILTERS ?

		-> WITHOUT THIS GUARANTEE, OUR JWT VALIDATION LOGIC (EXTRACTING TOKEN, VALIDATING SIGNATURE, SETTING UP SecurityContext) COULD POTENTIALLY be EXECUTED MULTIPLE TIMES for a SINGLE INCOMING REQUEST (Ex: IF the REQUEST GETS INTERNALLY FORWARDED to an ERROR PAGE, or in CERTAIN ASYNC PROCESSING SCENARIOS) -> THIS COULD lead to UNNECESSARY REPEATED PROCESSING, POTENTIAL PERFORMANCE OVERHEAD, OR in SOME EDGE CASES, INCONSISTENT BEHAVIOR

		-> OncePerRequestFilter GUARANTEES OUR doFilterInternal() LOGIC RUNS EXACTLY ONE TIME for EACH ORIGINAL, INCOMING HTTP REQUEST, MAKING it the IDEAL, RECOMMENDED BASE CLASS for IMPLEMENTING CUSTOM Authentication/AUTHORIZATION FILTERS (LIKE OUR JWT VALIDATION FILTER)

HOW we USE it (STRUCTURE):

		-> we EXTEND OncePerRequestFilter, and OVERRIDE its ABSTRACT METHOD "doFilterInternal()" WITH OUR CUSTOM LOGIC

Ex (TYPICAL STRUCTURE, as WE SAW EARLIER in the JWT IMPLEMENTATION QUESTION)::

	@Component
	public class JwtAuthenticationFilter extends OncePerRequestFilter {

		@Override
		protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
				throws ServletException, IOException {

			//STEP 1: EXTRACT TOKEN from "Authorization" HEADER
			String authHeader = request.getHeader("Authorization");

			//STEP 2: VALIDATE TOKEN (IF PRESENT and CORRECTLY FORMATTED)
			if (authHeader != null && authHeader.startsWith("Bearer ")) {
				String token = authHeader.substring(7);

				if (jwtUtil.validateToken(token)) {
					//STEP 3: SET UP SecurityContext WITH AUTHENTICATED USER's DETAILS
					String username = jwtUtil.extractUsername(token);
					UsernamePasswordAuthenticationToken authToken =
							new UsernamePasswordAuthenticationToken(username, null, Collections.emptyList());
					SecurityContextHolder.getContext().setAuthentication(authToken);
				}
			}

			//STEP 4: CRITICAL - ALWAYS CALL filterChain.doFilter() to PASS the REQUEST to the NEXT FILTER/Controller
			//(EVEN if Authentication FAILS, we LET the REQUEST PROCEED - SPRING SECURITY's LATER AUTHORIZATION CHECKS will ULTIMATELY REJECT UNAUTHORIZED REQUESTS APPROPRIATELY, BASED on OUR SecurityConfig RULES)
			filterChain.doFilter(request, response);
		}
	}

IMPORTANT NOTE: WE MUST ALWAYS CALL "filterChain.doFilter(request, response)" at the END of OUR doFilterInternal() METHOD (UNLESS we DELIBERATELY WANT to STOP/SHORT-CIRCUIT the REQUEST PROCESSING ENTIRELY, Ex: BY DIRECTLY WRITING an ERROR RESPONSE and RETURNING WITHOUT CALLING doFilter()) - FORGETTING this CALL is a COMMON MISTAKE that WOULD CAUSE the REQUEST to "HANG"/NEVER REACH the ACTUAL Controller

Interview Answer (Short):
"OncePerRequestFilter is an abstract class provided by Spring that guarantees its core filtering logic, in the doFilterInternal() method, executes exactly once per incoming HTTP request, regardless of internal request forwarding or dispatching that might otherwise cause a regular filter to run multiple times for the same request. This guarantee makes it the ideal base class for implementing custom authentication filters like a JWT validation filter, where we extract and validate the token, set up the SecurityContext if valid, and then always call filterChain.doFilter() to pass the request along to the next filter or controller, regardless of whether authentication succeeded."
