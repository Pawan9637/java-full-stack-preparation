# BeanFactory Vs ApplicationContext

---------------------------------------------------------------------------------------------
08) BeanFactory Vs ApplicationContext
---------------------------------------------------------------------------------------------

BeanFactory
	-> It is the basic/root interface for Spring IOC Container
	-> Provides basic functionality - bean creation & DI
	-> Uses Lazy Initialization (beans are created only when getBean() is called)
	-> Doesn't support annotation based configuration directly
	-> Doesn't support internationalization (i18n), event handling, AOP out of the box
	-> Rarely used directly in real-time projects

ApplicationContext
	-> It is a sub-interface of BeanFactory (extends BeanFactory)
	-> Provides all features of BeanFactory + additional enterprise features
	-> Uses Eager Initialization by default (singleton beans are created when container starts)
	-> Supports Annotation based configuration
	-> Supports internationalization (i18n), event publishing, AOP
	-> Most commonly used in real-time projects

Ex::

	ApplicationContext context = new ClassPathXmlApplicationContext("Spring-Beans.xml");

	BillCollector bc = context.getBean("billCollector", BillCollector.class);

Note: In real-time, we always use ApplicationContext (or its implementations like AnnotationConfigApplicationContext, ClassPathXmlApplicationContext) and not BeanFactory directly

Interview Answer (Short):
"BeanFactory is the basic IOC container which provides only DI and uses lazy initialization. ApplicationContext extends BeanFactory and provides additional features like eager initialization, annotation support, event handling, i18n and AOP. In real-time projects, we always use ApplicationContext."
