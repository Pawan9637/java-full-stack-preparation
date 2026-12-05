# Types of Autowiring in Spring

---------------------------------------------------------------------------------------------
14) Types of Autowiring in Spring
---------------------------------------------------------------------------------------------

-> Spring supports the following Autowiring modes:

1) byName

		-> If target class variable name matches with any bean id/name in configuration, IOC will inject that bean

		Ex::
			<bean id="dieselEng" class="in.ashokit.beans.DieselEngine" />

			<bean id="car" class="in.ashokit.beans.Car" autowire="byName"/>

2) byType

		-> Checks the data type of the variable. If any bean of that type is configured, it will inject that bean

		Ex::
			<bean id="xyz" class="in.ashokit.beans.DieselEngine" />

			<bean id="car" class="in.ashokit.beans.Car" autowire="byType">
			</bean>

		Note: If more than one bean matches the same type, we get "Ambiguity Problem"

		-> To overcome ambiguity problem, we use 'autowire-candidate=false'

			<bean id="xyz" class="in.ashokit.beans.DieselEngine" autowire-candidate="false"/>

3) constructor

		-> Same as byType, but injection happens through constructor

		Ex::
			<bean id="car" class="in.ashokit.beans.Car" autowire="constructor"/>

4) no

		-> Default mode - no autowiring, we need to do manual wiring using "ref"

Note: When autowiring is "byName" or "byType", Spring performs Setter Injection by default, and setter method is mandatory in target bean

-> In Annotation based configuration, we simply use @Autowired (internally works similar to byType, falls back to byName if multiple beans of same type found and uses @Qualifier to resolve ambiguity)

Interview Answer (Short):
"Spring supports 4 autowiring modes - byName (matches bean id with variable name), byType (matches bean type with variable type), constructor (same as byType but through constructor), and no (manual wiring using ref). In byType, if multiple beans of same type exist, we get ambiguity problem, which can be resolved using autowire-candidate=false or @Qualifier annotation."
