# 02) Authentication Vs Authorization

Authentication

	-> The PROCESS of VERIFYING "WHO" a USER IS (CONFIRMING the USER's IDENTITY)
	-> ANSWERS the Question: "ARE YOU REALLY WHO YOU CLAIM to be?"
	-> TYPICALLY DONE by VALIDATING CREDENTIALS (USERNAME/PASSWORD, TOKEN, BIOMETRIC, ETC)
	-> HAPPENS FIRST (BEFORE Authorization)
	-> RESULT: a CONFIRMED IDENTITY (Ex: "YOU are USER 'john123'")

	Ex (REAL-WORLD ANALOGY): SHOWING YOUR ID CARD/PASSPORT at an AIRPORT CHECK-IN COUNTER -> the STAFF VERIFIES YOUR IDENTITY MATCHES the DOCUMENT

	Ex (IN CODE/SYSTEM CONTEXT): LOGGING IN to an APPLICATION USING USERNAME and PASSWORD; the SYSTEM CHECKS IF THESE CREDENTIALS MATCH a VALID, EXISTING USER ACCOUNT

Authorization

	-> The PROCESS of DETERMINING "WHAT" an ALREADY-AUTHENTICATED USER is ALLOWED to DO/ACCESS (CHECKING PERMISSIONS/PRIVILEGES)
	-> ANSWERS the Question: "ARE YOU ALLOWED to DO THIS SPECIFIC ACTION/ACCESS THIS SPECIFIC RESOURCE?"
	-> HAPPENS AFTER Authentication (we MUST FIRST KNOW "WHO" the USER IS, BEFORE we can DECIDE "WHAT" they're ALLOWED to DO)
	-> RESULT: GRANT or DENY ACCESS to a SPECIFIC RESOURCE/ACTION, BASED on the USER's ROLES/PERMISSIONS

	Ex (REAL-WORLD ANALOGY): EVEN AFTER VERIFYING YOUR IDENTITY at the AIRPORT (Authentication), YOUR BOARDING PASS DETERMINES WHICH SPECIFIC GATE/FLIGHT/SEAT YOU're ALLOWED to ACCESS (Authorization) - a VALID ID DOESN'T MEAN YOU can BOARD ANY FLIGHT

	Ex (IN CODE/SYSTEM CONTEXT): AFTER LOGGING IN SUCCESSFULLY, an "ADMIN" USER MIGHT be ALLOWED to ACCESS "/admin/dashboard" ENDPOINT, BUT a REGULAR "USER" ROLE MIGHT be DENIED ACCESS to that SAME ENDPOINT (EVEN THOUGH BOTH are SUCCESSFULLY AUTHENTICATED/LOGGED IN)

Quick COMPARISON SUMMARY:

		-> Authentication: "WHO are YOU?" -> VERIFIES IDENTITY -> HAPPENS FIRST
		-> Authorization: "WHAT can YOU DO?" -> VERIFIES PERMISSIONS -> HAPPENS AFTER Authentication

In Spring Security TERMS:

		-> Authentication is HANDLED by AuthenticationManager, AuthenticationProvider, UserDetailsService
		-> Authorization is HANDLED by AccessDecisionManager, SecurityFilterChain RULES (Ex: hasRole(), hasAuthority()), @PreAuthorize/@Secured ANNOTATIONS

Interview Answer (Short):
"Authentication is the process of verifying who a user is, typically by validating credentials like username and password - it answers the question 'are you really who you claim to be?' Authorization happens after authentication and determines what an already-authenticated user is allowed to do or access, answering 'are you allowed to perform this specific action?' In Spring Security terms, authentication is handled by components like AuthenticationManager and UserDetailsService, while authorization is enforced through role/authority checks in the security filter chain or annotations like @PreAuthorize."
