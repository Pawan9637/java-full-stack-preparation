---------------------------------------------------------------------------------------------
21) What are Filters and Interceptors ?
---------------------------------------------------------------------------------------------

Filters

-> Filter is a Servlet API concept (part of Java EE / Jakarta Servlet specification, not Spring specific)

-> Filter intercepts the request BEFORE it reaches the Servlet (DispatcherServlet) and the response AFTER it leaves the Servlet

-> Used for low-level, generic processing (applicable to ANY web request, irrespective of Spring)

		Ex: Logging raw requests, CORS handling, Authentication token validation, Compressing response, Encoding

Ex::

	@Component
	public class LoggingFilter implements Filter {

		@Override
		public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
				throws IOException, ServletException {

			System.out.println("Request received: " + ((HttpServletRequest) request).getRequestURI());

			chain.doFilter(request, response); //pass to next filter/servlet

			System.out.println("Response sent");
		}
	}

Interceptors

-> Interceptor is a Spring MVC specific concept (not part of Servlet API)

-> Interceptor intercepts the request AFTER DispatcherServlet receives it, but BEFORE it reaches the Controller, and also after Controller execution

-> Used for Spring MVC specific processing (has access to Handler/Controller method details)

		Ex: Checking user role before calling controller, Logging controller execution time, Modifying model before view rendering

Ex::

	public class MyInterceptor implements HandlerInterceptor {

		@Override
		public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
			System.out.println("Before Controller method execution");
			return true; //true = continue, false = stop request processing
		}

		@Override
		public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) {
			System.out.println("After Controller method execution");
		}

		@Override
		public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
			System.out.println("After complete response is sent");
		}
	}

	//registering interceptor
	@Configuration
	public class WebConfig implements WebMvcConfigurer {

		@Override
		public void addInterceptors(InterceptorRegistry registry) {
			registry.addInterceptor(new MyInterceptor());
		}
	}

Interview Answer (Short):
"Filters are part of the Servlet API and intercept requests before they reach the DispatcherServlet, used for generic, framework-independent processing like logging or authentication. Interceptors are Spring MVC specific and intercept requests after DispatcherServlet but before the Controller, giving access to handler/controller details - used for cross cutting concerns specific to Spring MVC request processing."
