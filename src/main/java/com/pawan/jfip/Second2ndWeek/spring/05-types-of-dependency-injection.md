---------------------------------------------------------------------------------------------
05) Types of Dependency Injection
---------------------------------------------------------------------------------------------

-> We can perform Dependency Injection in 3 ways

		1) Setter Injection
		2) Constructor Injection
		3) Field Injection

1) Setter Injection

   -> Injecting dependent object using setter method

   Ex::
   BillCollector bc = new BillCollector();
   bc.setPayment(new CreditCardPayment());

   In Spring XML:

   	<bean id="billCollector" class="in.ashokit.BillCollector">
   		<property name="payment" ref="creditCard"/>
   	</bean>

2) Constructor Injection

   -> Injecting dependent object using constructor

   Ex::
   BillCollector bc = new BillCollector(new DebitcardPayment());

   In Spring XML:

   	<bean id="billCollector" class="in.ashokit.BillCollector">
   		<constructor-arg name="payment" ref="upi" />
   	</bean>

3) Field Injection

   -> Injecting dependent object directly into the variable (using reflection internally)

   Ex (Annotation Based):

   	@Component
   	public class BillCollector {

   		@Autowired
   		private IPayment payment;
   	}

Note: In Spring, @Autowired annotation can be applied on field, setter method or constructor to perform DI

Interview Answer (Short):
"There are 3 types of Dependency Injection - Setter Injection (using setter methods), Constructor Injection (using constructors), and Field Injection (directly into variables using @Autowired with reflection internally). Spring supports all three types using <property/>, <constructor-arg/> tags in XML, or @Autowired annotation."
