---------------------------------------------------------------------------------------------
17) What is DTO and why do we use it ?
---------------------------------------------------------------------------------------------

-> DTO stands for Data Transfer Object

-> DTO is a simple POJO class used to transfer data between different layers of the application (mainly between Client and Server, or Controller and Service)

-> Why NOT use Entity class directly in Controller/API layer ?

1) Security Concerns

		-> Entity might contain sensitive fields (password, internal flags) which we don't want to expose to client directly

2) Tight Coupling between API contract and Database structure

		-> If we use Entity directly, any change in database table structure will directly impact our API contract/response - which breaks client integration

3) Unnecessary Data Exposure

		-> Entity might have relationships (Ex: @OneToMany) mapped which can cause unnecessary heavy data or infinite recursion (JSON serialization issues) while converting to JSON

4) Different representation needed for API vs Database

		-> Sometimes API needs combined/different fields than what's stored in DB tables

=> So we use DTO as a separate layer between Entity (Database structure) and API Request/Response

Ex::

	Entity:

		@Entity
		public class User {
			@Id
			private Long id;
			private String name;
			private String email;
			private String password; //sensitive, should not be exposed
		}

	DTO:

		public class UserDto {
			private String name;
			private String email;
			//no password field, no sensitive data
		}

-> We use libraries like ModelMapper or MapStruct (or manual mapping) to convert Entity <-> DTO

Interview Answer (Short):
"DTO (Data Transfer Object) is a POJO used to transfer data between layers, especially between client and server in REST APIs. We use DTOs instead of exposing Entity classes directly, to avoid exposing sensitive fields, to decouple our API contract from database structure changes, and to avoid issues like infinite recursion or unnecessary nested data while converting Entity relationships to JSON."
