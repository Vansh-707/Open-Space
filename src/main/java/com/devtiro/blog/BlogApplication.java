package com.devtiro.blog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BlogApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlogApplication.class, args);
	}

}

// mapstruct:-  the code generator whihc simplify the conversion bt domain entity and dto
//  to ensure proper seperation bw persistence and presentation layer

// lombok :- to create domain classes faster, we have to mention seperately the version of mastruct and lombok to ensure compatibility . 

// enetity -> repo -> dto -> services -> service impl -> mappers -> controller -> error handling -> security . 


// domain/entities :- the JPA entity class . 
// repositiories :- persistence layer . it contains the mathods that the JPA entity will perform, it is interface not class . 
// controllers :- to create the endpoints for corresponding functionalities mentioned in the repositories classes . It handles the user requests by the URL as mentioned in the endpoint .

// dtos :- for using the entities parameters that lie in Data(correct) layer to some Businees(correct) layer . It is used for controllers
// services :- it is interface not class. it contians all the methods that will further be implemented by controller class .  @Service :- its object will be directly injected/ made avaialable in controller class . 

// mappers :- since the controller class take the Reuqest from API via mappings, so, in response we cannot directly return in common data types, like, List, HashMap, etc. , so we need a mapper to convert to Response and sent vai API calling . 

// config :- spring security requires authentication for all endpoints so we create config class
// security :- it b ridges the gap between the entity and details classes when the authorization is required . 

// JWT :- for authentication we require dedicated dto to handle login request and access to resources . 

// steps for spring security :- 

// 1. add necessary dependencies . 
// 2. create "config" package for securityConfig -> to configure spring security attributes and manages auth or non auth access to various endpoints . 
// 3. create "security" package for loading the user details and override UserDetails (default class) ans cretae BlogUserDeatailsService class which will tell spring boot on how to look for user based on its provided details in the database . 
// 4. create seperate dtos for LoginRequest, AuthResponse to authenticate and generate JWT token for user logins . 
// 5. create the authentication service in "service" folder to provide methods for token creation, verification in jwt authentication and provide its implementation . 
// 6. create the AuthController for the endpoint to provide jwt authentication . 
// 7. create the error handling for BadCredentialsException . 
// 8. the main implementation of JWT Authentication is implemented using "AuthenticationServiceImple" class
// 9. the secret created in "AuthenticationServiceImple" class is instantitaed in the application.properties file which we manually choose of our own (256 bit key) . 
// 10. create the jwt authentication filter class inside "security" folder for implement the auth filter -> Validation of token is done . 
// jwt auth filter :- it extsnds OncePerRequestFilter

// authentication :- who the user the is?
// authorization :- what the user can access?

// Spring secuirty :- it manages password encoding, RBAC(role based access control), seesion management, OAuth2, JWT, etc. 
// Filter :- the first line of defence, it inspects every request before it even touches the controller . 
// Username and password Auth filter :- it read login credential a,d triggers authentication
// JWT Auth Filter  :- to add custom filters

// spring security contains spring filter chain whihc is a collections of such filters

// workflow :- 
// -> user sends credential via HTTP rquest
// -> capture request by filter
// -> fetch user details (it uses the user details service to tell who is the user -> it tells spring " here is how to look for user from the database") . 
// -> spring does not store passowrd in plain text, but, it uses password encoder to store password hashcode, then, it compares the user enetered passowrd hashcode with the hashcode saved in database . 
// it uses BCrypt password encoder

// spring-boot-starter-secuity :- the spring boot creates the default user and passowrd, the login form is auto created, and all endpoints require authentication . 
// we can also use the custom root user by saving its name and details in "SecurityConfig" class 

// we can mention /public and /admin to prove RBAC by mentioning these in front of API endpoint inside "security/jwtAuthencticationFilter" . 

// for creating OAuth2 login page :- we add some deatisl to application.yml file, it will redirect ot google, and, handle the callback . 