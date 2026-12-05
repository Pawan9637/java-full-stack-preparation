---------------------------------------------------------------------------------------------
23) How do you implement Logging in Spring Boot ?
---------------------------------------------------------------------------------------------

-> Spring Boot has built-in support for Logging, no extra dependency needed for basic logging

-> By default, Spring Boot uses:

		Logback (default logging framework)

-> Spring Boot internally uses SLF4J (Simple Logging Facade for Java) as an abstraction layer

		(SLF4J is just an interface/facade, actual implementation is done by Logback/Log4j2)

-> We use Logger in our classes like this:

Ex::

	import org.slf4j.Logger;
	import org.slf4j.LoggerFactory;

	@Service
	public class UserServiceImpl implements UserService {

		private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

		public User saveUser(User user) {

			logger.info("Saving user: {}", user.getName());

			try {
				//business logic
			} catch (Exception ex) {
				logger.error("Error occurred while saving user", ex);
			}

			return user;
		}
	}

-> We can also use @Slf4j annotation (from Lombok library) to avoid writing Logger boilerplate code manually

Ex::

	@Slf4j
	@Service
	public class UserServiceImpl implements UserService {

		public User saveUser(User user) {
			log.info("Saving user: {}", user.getName());
			return user;
		}
	}

-> Logging Levels (from lowest to highest severity):

		TRACE -> DEBUG -> INFO -> WARN -> ERROR

-> We configure logging level in application.properties:

		logging.level.root=INFO
		logging.level.in.ashokit=DEBUG

-> We can also configure logging to write into a file:

		logging.file.name=app.log
		logging.file.path=/var/logs

-> For Microservices, we use Centralized Logging using ELK Stack (Elasticsearch, Logstash, Kibana) or tools like Splunk

Interview Answer (Short):
"Spring Boot uses SLF4J as a logging facade with Logback as the default implementation. We create a Logger instance using LoggerFactory.getLogger() (or use @Slf4j annotation from Lombok to reduce boilerplate), and use methods like info(), debug(), warn(), error() to log messages at different severity levels. We configure logging levels and file output through application.properties, and in microservices, we typically use centralized logging tools like the ELK stack."
