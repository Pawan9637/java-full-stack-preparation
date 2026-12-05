# 01) What is Spring Security ?

-> Spring Security is a POWERFUL, HIGHLY CUSTOMIZABLE FRAMEWORK (PART of the SPRING ECOSYSTEM) USED to PROVIDE Authentication, Authorization, and PROTECTION AGAINST COMMON SECURITY VULNERABILITIES/ATTACKS for Java/Spring APPLICATIONS

-> Spring Security is the DE-FACTO STANDARD SECURITY FRAMEWORK for Spring/Spring Boot APPLICATIONS - WIDELY USED in REAL-TIME PROJECTS to SECURE BOTH WEB APPLICATIONS and REST APIs/Microservices

-> Spring Security PROVIDES:

		1) Authentication SUPPORT -> VERIFYING "WHO" the USER IS (USERNAME/PASSWORD, JWT TOKENS, OAuth2, LDAP, ETC)

		2) Authorization SUPPORT -> CONTROLLING "WHAT" an AUTHENTICATED USER is ALLOWED to ACCESS/DO (ROLE-BASED, PERMISSION-BASED ACCESS CONTROL)

		3) PROTECTION AGAINST COMMON ATTACKS -> CSRF (Cross-Site Request Forgery), SESSION FIXATION, CLICKJACKING, ETC (MANY of THESE PROTECTIONS are ENABLED by DEFAULT)

		4) INTEGRATION WITH VARIOUS Authentication MECHANISMS -> FORM-BASED LOGIN, BASIC AUTH, JWT-BASED Authentication, OAuth2/OpenID Connect (SSO WITH Google, Facebook, ETC)

		5) PASSWORD ENCODING/HASHING SUPPORT (BCrypt, ETC) - to AVOID STORING PLAIN-TEXT PASSWORDS

-> HOW Spring Security WORKS INTERNALLY (HIGH-LEVEL CONCEPT) -> Spring Security WORKS USING a CHAIN of "FILTERS" (THE "Security Filter Chain") that INTERCEPT EVERY INCOMING HTTP REQUEST, BEFORE it REACHES the ACTUAL Controller -> THESE FILTERS PERFORM Authentication/Authorization CHECKS, and EITHER ALLOW the REQUEST to PROCEED, OR REJECT it (Ex: RETURNING a 401 Unauthorized OR 403 Forbidden RESPONSE)

Ex (BASIC Spring Security DEPENDENCY)::

	<dependency>
		<groupId>org.springframework.boot</groupId>
		<artifactId>spring-boot-starter-security</artifactId>
	</dependency>

Note: The MOMENT we ADD "spring-boot-starter-security" DEPENDENCY to a Spring Boot PROJECT, Spring Security AUTOMATICALLY SECURES ALL ENDPOINTS by DEFAULT (REQUIRING BASIC AUTH WITH an AUTO-GENERATED PASSWORD, PRINTED in the CONSOLE LOGS) - WE THEN CUSTOMIZE THIS DEFAULT BEHAVIOR BASED on OUR APPLICATION's SPECIFIC SECURITY REQUIREMENTS

Interview Answer (Short):
"Spring Security is the standard security framework for Spring/Spring Boot applications, providing authentication (verifying who the user is), authorization (controlling what an authenticated user can access), and built-in protection against common attacks like CSRF and session fixation. It works internally using a chain of filters that intercept every incoming HTTP request before it reaches the controller, performing security checks and either allowing the request to proceed or rejecting it. The moment we add the spring-boot-starter-security dependency, Spring Security automatically secures all endpoints by default, which we then customize based on our application's specific requirements like JWT-based authentication or role-based access control."
