# What is Autowiring

---------------------------------------------------------------------------------------------
13) What is Autowiring ?
---------------------------------------------------------------------------------------------

-> In our application several classes will be available

-> One class wants to talk to another class (dependency)

-> Normally, we tell IOC container which object to inject using "ref" attribute - this is called Manual Wiring

		<bean id="billCollector" class="in.ashokit.BillCollector">
			<constructor-arg name="payment" ref="upi" />
		</bean>

-> Spring IOC also supports Autowiring concept

=> Autowiring means Spring IOC has the capability to automatically identify the dependent bean and inject it into the target bean, without us specifying "ref" explicitly

Ex (Annotation based)::

	@Component
	public class BillCollector {

		@Autowired
		private IPayment payment; //Spring will automatically inject matching bean
	}

Note: @Autowired annotation is used to enable autowiring on field, setter method or constructor

Interview Answer (Short):
"Autowiring is a feature of Spring IOC container where it automatically identifies the dependent bean and injects it into the target bean, without us explicitly specifying the 'ref' attribute. We can enable autowiring using @Autowired annotation or using the 'autowire' attribute in XML configuration."
