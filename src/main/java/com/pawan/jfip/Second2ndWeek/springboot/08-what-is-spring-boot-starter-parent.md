---------------------------------------------------------------------------------------------
08) What is Spring Boot Starter Parent ?
---------------------------------------------------------------------------------------------

-> spring-boot-starter-parent is a special "parent" POM (Project Object Model) that we configure in our project's pom.xml

Ex::

	<parent>
		<groupId>org.springframework.boot</groupId>
		<artifactId>spring-boot-starter-parent</artifactId>
		<version>3.2.0</version>
	</parent>

-> By inheriting from spring-boot-starter-parent, our project gets:

1) Dependency Management

		-> We don't need to specify version for Spring Boot related dependencies, parent POM manages compatible versions for us

		Ex::
			<dependency>
				<groupId>org.springframework.boot</groupId>
				<artifactId>spring-boot-starter-web</artifactId>
				<!-- no version needed -->
			</dependency>

2) Default Plugin Configuration

		-> Plugins like spring-boot-maven-plugin (used to build executable jar) come pre-configured

3) Default Properties

		-> Default Java version, encoding (UTF-8), resource filtering etc are pre-configured

4) Default Profiles

		-> Common build profiles are inherited

Note: If our organization already has its own parent POM, we cannot directly inherit from spring-boot-starter-parent. In that case, we use <dependencyManagement> with "spring-boot-dependencies" BOM (Bill of Materials) instead

Interview Answer (Short):
"spring-boot-starter-parent is a parent POM that our project inherits from, which provides default dependency version management, default plugin configurations (like spring-boot-maven-plugin) and default properties - so we don't have to manually specify versions for Spring Boot dependencies. If our project already has a different parent POM, we can use the spring-boot-dependencies BOM instead via dependencyManagement."
