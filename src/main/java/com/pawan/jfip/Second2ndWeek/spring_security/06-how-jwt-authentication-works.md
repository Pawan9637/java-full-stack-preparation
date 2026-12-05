# 06) How JWT Authentication works ?

-> JWT Authentication FOLLOWS a SPECIFIC FLOW INVOLVING the CLIENT and SERVER, TYPICALLY BROKEN down INTO THESE STEPS:

STEP 1: USER LOGS IN (PROVIDES CREDENTIALS)

		-> the CLIENT (Ex: a WEB/MOBILE APP) SENDS a LOGIN REQUEST to the SERVER, WITH USERNAME and PASSWORD (Ex: POST /api/auth/login)

STEP 2: SERVER VALIDATES CREDENTIALS

		-> the SERVER VERIFIES the PROVIDED USERNAME/PASSWORD AGAINST the DATABASE (TYPICALLY USING Spring Security's AuthenticationManager, WHICH DELEGATES to a UserDetailsService and a PasswordEncoder to COMPARE the PROVIDED PASSWORD WITH the STORED, HASHED PASSWORD)

STEP 3: SERVER GENERATES and RETURNS a JWT TOKEN

		-> IF CREDENTIALS are VALID, the SERVER GENERATES a JWT TOKEN (CONTAINING the USER's IDENTITY, ROLES, and an EXPIRATION TIME), SIGNS it WITH a SECRET KEY, and RETURNS it to the CLIENT (TYPICALLY in the RESPONSE BODY)

STEP 4: CLIENT STORES the TOKEN

		-> the CLIENT STORES THIS TOKEN (TYPICALLY in LOCAL STORAGE, SESSION STORAGE, OR a SECURE COOKIE, DEPENDING on the APPLICATION TYPE/SECURITY REQUIREMENTS)

STEP 5: CLIENT SENDS the TOKEN WITH EVERY SUBSEQUENT REQUEST

		-> for EVERY SUBSEQUENT REQUEST to a PROTECTED ENDPOINT, the CLIENT INCLUDES the JWT TOKEN in the "Authorization" HTTP HEADER, USING the "Bearer" SCHEME

				Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJqb2huMTIzIiwicm9sZSI6IkFETUlOIn0.4f8b2e1a9c3d7f6e5a2b1c8d9e0f3a4b5c6d7e8f9a0b1c2d3e4f5a6b7c8d9e0f

STEP 6: SERVER VALIDATES the TOKEN (on EVERY REQUEST)

		-> a CUSTOM FILTER (TYPICALLY EXTENDING "OnceperRequestFilter" in Spring Security - we'll COVER THIS in DETAIL in an UPCOMING QUESTION) INTERCEPTS the INCOMING REQUEST, EXTRACTS the TOKEN FROM the Authorization HEADER, and PERFORMS the FOLLOWING CHECKS:

				1) VERIFIES the TOKEN's SIGNATURE (USING the SAME SECRET KEY USED to SIGN it) -> ENSURES it HASN'T been TAMPERED WITH
				2) CHECKS IF the TOKEN has EXPIRED (BASED on the "exp" CLAIM)
				3) EXTRACTS the USER's IDENTITY/ROLES FROM the TOKEN's PAYLOAD

STEP 7: SERVER SETS UP the SECURITY CONTEXT and PROCEEDS

		-> IF the TOKEN is VALID, the SERVER SETS UP the Spring Security "SecurityContext" WITH the AUTHENTICATED USER's DETAILS (so DOWNSTREAM code, Ex: Controller METHODS WITH @PreAuthorize, KNOWS "WHO" the CURRENT USER IS), and ALLOWS the REQUEST to PROCEED to the ACTUAL Controller

		-> IF the TOKEN is INVALID/EXPIRED/MISSING, the SERVER REJECTS the REQUEST (TYPICALLY RETURNING a "401 Unauthorized" RESPONSE)

VISUAL FLOW SUMMARY (in PROSE)::

		CLIENT --LOGIN(username, password)--> SERVER
		SERVER --VALIDATES credentials, GENERATES JWT--> CLIENT (RETURNS TOKEN)
		CLIENT --STORES TOKEN--

		CLIENT --REQUEST + "Authorization: Bearer <token>"--> SERVER
		SERVER --VALIDATES TOKEN (Signature, Expiry)--> EXTRACTS USER INFO --> SETS SecurityContext --> PROCEEDS to Controller
		(IF INVALID) --> RETURNS 401 Unauthorized

IMPORTANT NOTE: NOTICE that the SERVER does NOT NEED to STORE/REMEMBER ANYTHING ABOUT the LOGGED-IN USER BETWEEN REQUESTS (NO SESSION STORAGE) -> EVERY REQUEST is INDEPENDENTLY VALIDATED, JUST BASED on the TOKEN ITSELF -> THIS is EXACTLY WHAT MAKES JWT Authentication "STATELESS"

Interview Answer (Short):
"JWT Authentication works by the client first sending login credentials to the server, which validates them and, if successful, generates a signed JWT token containing the user's identity and roles, returning it to the client. The client stores this token and includes it in the Authorization header (as a Bearer token) with every subsequent request to protected endpoints. A custom filter on the server intercepts each request, validates the token's signature and expiration, extracts the user's identity from the payload, and sets up the Security Context before allowing the request to proceed - importantly, the server doesn't need to store any session state between requests, since each request is independently validated using just the token itself, which is what makes JWT authentication stateless."
