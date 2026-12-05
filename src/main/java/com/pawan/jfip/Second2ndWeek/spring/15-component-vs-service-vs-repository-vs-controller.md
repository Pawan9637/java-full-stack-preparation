# @Component Vs @Service Vs @Repository Vs @Controller

---------------------------------------------------------------------------------------------
15) @Component Vs @Service Vs @Repository Vs @Controller
---------------------------------------------------------------------------------------------

-> All four are "Stereotype Annotations" used for Component Scanning

-> @Service, @Repository, @Controller are specializations of @Component (internally annotated with @Component)

@Component
	-> Generic annotation, can be used on any class
	-> No extra feature

@Service
	-> Used on Service Layer (Business Logic) classes
	-> No extra feature, used for readability

@Repository
	-> Used on Persistence Layer (DAO) classes
	-> Extra Feature: Exception Translation (converts SQLException to Spring's DataAccessException)

@Controller
	-> Used on Web Layer (Presentation Layer) classes
	-> Methods return View names

@RestController
	-> Combination of @Controller + @ResponseBody
	-> Used in REST API / Microservices
	-> Methods return Data (JSON/XML) directly

Note: Functionality wise all are same (Spring treats all as Spring Beans), but we use specific annotations for specific layers to improve readability and maintainability (Layered Architecture)

Interview Answer (Short):
"@Component is a generic stereotype annotation. @Service, @Repository and @Controller are specializations of @Component used for Service Layer, Persistence Layer and Web Layer respectively. Functionality wise all of them register the class as a Spring Bean, but @Repository additionally provides Exception Translation. We use layer-specific annotations to follow Layered Architecture and improve code readability."
