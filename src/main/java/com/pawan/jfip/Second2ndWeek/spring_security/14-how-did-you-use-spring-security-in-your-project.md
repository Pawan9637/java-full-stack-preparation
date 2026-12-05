# 14) How did you use Spring Security in your project ?

-> This is an EXPERIENCE-based QUESTION, CUSTOMIZE BASED on YOUR ACTUAL PROJECT

-> Sample ANSWER STRUCTURE:

"In MY PROJECT, I IMPLEMENTED Spring Security WITH JWT-BASED Authentication for OUR REST API/Microservices ARCHITECTURE:

1) AUTHENTICATION SETUP -> I CONFIGURED a CUSTOM UserDetailsService that LOADED USER DETAILS (USERNAME, HASHED PASSWORD, ROLES) FROM OUR DATABASE, INTEGRATED WITH Spring Security's AuthenticationManager for VALIDATING LOGIN CREDENTIALS DURING the LOGIN PROCESS.

2) PASSWORD SECURITY -> I USED BCryptPasswordEncoder for HASHING USER PASSWORDS BEFORE STORING THEM in the DATABASE, ENSURING WE NEVER STORED PLAIN-TEXT PASSWORDS, and USED its matches() METHOD for SECURELY VALIDATING LOGIN ATTEMPTS.

3) JWT TOKEN GENERATION/VALIDATION -> I BUILT a JwtUtil COMPONENT (USING the "jjwt" LIBRARY) for GENERATING SIGNED TOKENS (WITH USER ID, ROLES, and an EXPIRATION CLAIM) UPON SUCCESSFUL LOGIN, and for VALIDATING/PARSING INCOMING TOKENS on SUBSEQUENT REQUESTS.

4) CUSTOM FILTER -> I IMPLEMENTED a JwtAuthenticationFilter EXTENDING OncePerRequestFilter, WHICH INTERCEPTED EVERY INCOMING REQUEST, EXTRACTED and VALIDATED the JWT FROM the Authorization HEADER, and SET UP the SecurityContext ACCORDINGLY, BEFORE the REQUEST REACHED OUR Controllers.

5) ROLE-BASED AUTHORIZATION -> I USED a COMBINATION of URL-BASED RULES in OUR SecurityConfig (Ex: RESTRICTING "/api/admin/**" to ONLY "ADMIN" ROLE) and METHOD-LEVEL @PreAuthorize ANNOTATIONS for MORE GRANULAR ACCESS CONTROL on SPECIFIC SERVICE METHODS (Ex: ENSURING ONLY the RESOURCE OWNER or an ADMIN COULD MODIFY CERTAIN DATA).

6) STATELESS CONFIGURATION -> SINCE we BUILT REST APIs CONSUMED by a SEPARATE REACT FRONTEND and MOBILE APPS, I CONFIGURED Spring Security's SESSION MANAGEMENT as STATELESS (SessionCreationPolicy.STATELESS), and DISABLED CSRF PROTECTION ACCORDINGLY, SINCE our JWT TOKENS were STORED in the CLIENT's LocalStorage and SENT via the Authorization HEADER, NOT VIA COOKIES.

7) CORS CONFIGURATION -> SINCE our FRONTEND and BACKEND were HOSTED on DIFFERENT ORIGINS, I CONFIGURED CORS GLOBALLY to EXPLICITLY ALLOW ONLY our TRUSTED FRONTEND ORIGIN(s), RATHER than USING a WILDCARD, ESPECIALLY SINCE we WERE SENDING Authorization HEADERS WITH EACH REQUEST.

8) EXCEPTION HANDLING -> I INTEGRATED Spring Security's Authentication/Authorization FAILURES WITH our GLOBAL @RestControllerAdvice EXCEPTION HANDLER, to RETURN CONSISTENT, STRUCTURED ERROR RESPONSES (401 for UNAUTHENTICATED, 403 for UNAUTHORIZED) ACROSS our ENTIRE API."

Note: REPLACE THIS WITH YOUR ACTUAL PROJECT's SPECIFIC USE CASES and BUSINESS CONTEXT

Interview Answer (Short):
"In my project, I implemented Spring Security with JWT-based authentication for our REST API - using a custom UserDetailsService integrated with Spring Security's AuthenticationManager for login validation, BCryptPasswordEncoder for secure password hashing, and a custom JwtAuthenticationFilter extending OncePerRequestFilter to validate tokens on every request and set up the SecurityContext. I configured role-based authorization using a combination of URL-based rules and method-level @PreAuthorize annotations, set session management to stateless and disabled CSRF since we used header-based JWT tokens rather than cookies, configured CORS to explicitly allow only our trusted frontend origin, and integrated security exceptions with our global exception handler to return consistent 401/403 error responses across the API."
