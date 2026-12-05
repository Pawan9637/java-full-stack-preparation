---------------------------------------------------------------------------------------------
06) How Auto Configuration works ?
---------------------------------------------------------------------------------------------

-> Auto Configuration works using the following flow:

1) @EnableAutoConfiguration annotation triggers the auto configuration process

2) Spring Boot internally refers to a file:

		META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports

		(in older versions it was META-INF/spring.factories)

3) This file contains a list of Auto Configuration classes

		Ex: DataSourceAutoConfiguration, WebMvcAutoConfiguration, JpaAutoConfiguration etc

4) Each Auto Configuration class is annotated with @Conditional annotations like:

		@ConditionalOnClass        -> applies config only if a specific class is present in classpath
		@ConditionalOnMissingBean  -> applies config only if a bean is NOT already defined by user
		@ConditionalOnProperty     -> applies config only if a specific property is set

Ex (Conceptual)::

	@Configuration
	@ConditionalOnClass(DataSource.class)
	public class DataSourceAutoConfiguration {

		@Bean
		@ConditionalOnMissingBean
		public DataSource dataSource() {
			//creates DataSource bean automatically
		}
	}

5) Based on these conditions, Spring Boot decides WHICH beans to auto-configure and WHICH to skip

Note: If we define our OWN bean (Ex: our own DataSource bean), Spring Boot's auto-configuration will back off (because of @ConditionalOnMissingBean) and use OUR bean instead

Interview Answer (Short):
"Auto Configuration works by scanning a list of pre-defined Auto Configuration classes (registered in AutoConfiguration.imports file), and each of these classes uses conditional annotations like @ConditionalOnClass and @ConditionalOnMissingBean to decide whether to configure a particular bean - based on what's present in classpath and whether the user has already defined that bean themselves. If the user defines their own bean, Spring Boot's auto-configuration backs off and uses the user's bean."
