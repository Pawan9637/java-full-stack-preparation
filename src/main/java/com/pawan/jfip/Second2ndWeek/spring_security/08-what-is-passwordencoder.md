# 08) What is PasswordEncoder ?

-> PasswordEncoder is an INTERFACE in Spring Security USED to ENCODE (HASH) PASSWORDS BEFORE STORING THEM in the DATABASE, and to VERIFY/MATCH a RAW (PLAIN-TEXT) PASSWORD AGAINST an ALREADY-ENCODED PASSWORD DURING LOGIN

-> WHY do we NEED this ? -> STORING PASSWORDS in PLAIN-TEXT in the DATABASE is a MAJOR SECURITY RISK -> IF the DATABASE is EVER COMPROMISED/BREACHED, ALL USER PASSWORDS WOULD be IMMEDIATELY EXPOSED -> INSTEAD, we STORE a ONE-WAY HASHED VERSION of the PASSWORD, SO EVEN IF the DATABASE is COMPROMISED, the ACTUAL PASSWORDS REMAIN PROTECTED (HASHING is DESIGNED to be COMPUTATIONALLY INFEASIBLE to REVERSE)

KEY METHODS in PasswordEncoder INTERFACE:

		String encode(CharSequence rawPassword)                              -> ENCODES/HASHES a RAW PASSWORD
		boolean matches(CharSequence rawPassword, String encodedPassword)    -> CHECKS IF a RAW PASSWORD MATCHES an ALREADY-ENCODED PASSWORD (USED DURING LOGIN VALIDATION)

MOST COMMONLY USED IMPLEMENTATION: BCryptPasswordEncoder

		-> USES the "BCrypt" HASHING ALGORITHM, WHICH is SPECIFICALLY DESIGNED for PASSWORD HASHING (UNLIKE GENERAL-PURPOSE HASHING ALGORITHMS LIKE MD5 or SHA-1, WHICH are CONSIDERED INSECURE for PASSWORD STORAGE TODAY, SINCE THEY're TOO FAST and VULNERABLE to BRUTE-FORCE/RAINBOW TABLE ATTACKS)

		-> BCrypt is INTENTIONALLY SLOW (CONFIGURABLE "WORK FACTOR"/"STRENGTH"), MAKING BRUTE-FORCE ATTACKS COMPUTATIONALLY EXPENSIVE and IMPRACTICAL

		-> BCrypt AUTOMATICALLY GENERATES a RANDOM "SALT" for EACH PASSWORD BEFORE HASHING (a SALT is RANDOM DATA ADDED to the PASSWORD BEFORE HASHING, ENSURING that EVEN IF TWO USERS HAVE the SAME PASSWORD, THEIR STORED HASHED VALUES will be COMPLETELY DIFFERENT - THIS PREVENTS "RAINBOW TABLE" ATTACKS, WHERE ATTACKERS USE PRECOMPUTED HASH TABLES to REVERSE-LOOKUP COMMON PASSWORDS)

Ex (CONFIGURING BCryptPasswordEncoder as a Spring BEAN)::

	@Configuration
	public class SecurityConfig {

		@Bean
		public PasswordEncoder passwordEncoder() {
			return new BCryptPasswordEncoder();
		}
	}

Ex (USING PasswordEncoder WHILE REGISTERING a NEW USER)::

	@Service
	public class UserServiceImpl implements UserService {

		@Autowired
		private PasswordEncoder passwordEncoder;

		@Autowired
		private UserRepository userRepository;

		public void registerUser(User user) {
			String hashedPassword = passwordEncoder.encode(user.getPassword());  //HASH the PASSWORD BEFORE SAVING
			user.setPassword(hashedPassword);
			userRepository.save(user);
		}
	}

Ex (HOW Spring Security INTERNALLY USES matches() DURING LOGIN, CONCEPTUALLY)::

	//WHEN a USER TRIES to LOGIN WITH a RAW PASSWORD, Spring Security's AuthenticationProvider INTERNALLY DOES SOMETHING LIKE:

	boolean isPasswordCorrect = passwordEncoder.matches(rawPasswordEnteredByUser, hashedPasswordStoredInDatabase);

	//NOTE: We do NOT "DECODE"/"REVERSE" the STORED HASH to COMPARE -> INSTEAD, we HASH the RAW INPUT PASSWORD (USING the SAME ALGORITHM/SALT EXTRACTED from the STORED HASH) and COMPARE the RESULTING HASHES -> THIS is WHY BCrypt HASHING is "ONE-WAY" (IRREVERSIBLE)

Interview Answer (Short):
"PasswordEncoder is a Spring Security interface used to hash passwords before storing them in the database and to verify a raw password against an already-hashed password during login, instead of comparing plain-text passwords directly. The most commonly used implementation is BCryptPasswordEncoder, which uses the BCrypt algorithm specifically designed for password hashing - it's intentionally slow to make brute-force attacks impractical, and automatically generates a random salt for each password, ensuring that even identical passwords produce completely different hashed values, which protects against rainbow table attacks."
