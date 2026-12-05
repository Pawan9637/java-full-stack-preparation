---------------------------------------------------------------------------------------------
22) Difference between Filter and Interceptor
---------------------------------------------------------------------------------------------

Filter
	-> Part of Servlet API (Java EE / Jakarta EE specification)
	-> Works at Servlet Container level (before DispatcherServlet)
	-> Framework independent - works with ANY Java web application (not just Spring)
	-> Doesn't have access to Handler/Controller information
	-> Configured using web.xml or @WebFilter / FilterRegistrationBean
	-> Executes BEFORE request reaches DispatcherServlet and AFTER response leaves it
	-> Used for: Authentication, Logging raw request, CORS, Compression, Encoding

Interceptor
	-> Part of Spring MVC Framework (Spring specific)
	-> Works at Spring MVC level (after DispatcherServlet, before Controller)
	-> Spring specific - only works in Spring MVC applications
	-> Has access to Handler/Controller method information (via HandlerMethod)
	-> Configured using WebMvcConfigurer (addInterceptors method)
	-> Has 3 methods: preHandle(), postHandle(), afterCompletion()
	-> Used for: Role based access checks, Controller execution time logging, Modifying ModelAndView

Note: Request Flow Order:

		Client --> Filter --> DispatcherServlet --> Interceptor (preHandle) --> Controller --> Interceptor (postHandle) --> View --> Interceptor (afterCompletion) --> Filter --> Client

Interview Answer (Short):
"The key difference is that Filter is a Servlet API concept that works before the request reaches DispatcherServlet and is framework independent, while Interceptor is a Spring MVC specific concept that works after DispatcherServlet but before the Controller, with access to handler/controller details. Filters are used for generic processing like authentication or CORS, while Interceptors are used for Spring MVC specific cross-cutting concerns like role checks or logging controller execution time."
