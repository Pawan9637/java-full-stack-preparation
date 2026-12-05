# What is Spring IOC Container

---------------------------------------------------------------------------------------------
07) What is Spring IOC Container ?
---------------------------------------------------------------------------------------------

-> Spring IOC Container is the core of Spring Framework

-> It is responsible for:

		1) Creating Objects (Beans)
		2) Managing the complete life cycle of beans
		3) Performing Dependency Injection among beans
		4) Managing Bean Scopes (singleton, prototype etc)

-> IOC Container reads the configuration metadata (XML file / Java Config / Annotations) and based on that it creates and manages beans

-> Spring provides 2 types of IOC Containers:

		1) BeanFactory
		2) ApplicationContext

Note: ApplicationContext is built on top of BeanFactory and provides additional enterprise level features

-> Internally, IOC Container uses Reflection API to create objects and inject dependencies

Interview Answer (Short):
"Spring IOC Container is the core component of Spring which is responsible for creating, configuring, managing the life cycle of beans and performing dependency injection among them, based on the configuration metadata provided either through XML, Java Config or Annotations. Spring provides two containers - BeanFactory and ApplicationContext."
