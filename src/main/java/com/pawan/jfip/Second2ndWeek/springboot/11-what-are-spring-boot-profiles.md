---------------------------------------------------------------------------------------------
11) What are Spring Boot Profiles ?
---------------------------------------------------------------------------------------------

-> Spring Boot Profiles is a feature which allows us to define different configurations/beans for different environments and activate only the required one at runtime

-> We can use Profiles in 2 ways:

1) Profile-specific Property Files

		application-dev.properties
		application-prod.properties

2) Profile-specific Beans

		-> We can tell Spring to create a particular bean ONLY when a specific profile is active

		Ex::
			@Service
			@Profile("dev")
			public class DevEmailServiceImpl implements EmailService {
				//sends email to a test/dummy mailbox in dev
			}

			@Service
			@Profile("prod")
			public class ProdEmailServiceImpl implements EmailService {
				//sends actual email in production
			}

-> We activate a profile using:

		spring.profiles.active=dev

-> We can also activate MULTIPLE profiles together:

		spring.profiles.active=dev,debug

-> We can also define Profile Groups (Spring Boot 2.4+) to combine multiple profiles under one name

Note: If no profile is set, Spring Boot uses the "default" profile (application.properties)

Interview Answer (Short):
"Spring Boot Profiles allow us to maintain different sets of configurations and beans for different environments like dev, qa, prod, and activate only the required one using spring.profiles.active property. We can create profile-specific property files (application-dev.properties) or profile-specific beans using @Profile annotation."
