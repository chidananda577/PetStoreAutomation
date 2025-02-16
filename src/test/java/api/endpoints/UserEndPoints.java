package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
//UserEnpoints.java
//created for perfrom create, read, update , delete request the user api

public class UserEndPoints {
	
	public static Response createUser(User userpayload){
		Response reponse = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(userpayload)
		.when()
			.post(Routes.post_url);
			
		return reponse;
	}
	
	public static Response readUser(String userName) {
		Response response = given()
			.pathParam("username", userName)
		.when()
			.get(Routes.get_url);
		
		return response;
	}
	
	public static Response updateUser(String userName, User userpayload){
		Response reponse = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("username", userName)
			.body(userpayload)		
		.when()
			.put(Routes.update_url);
			
		return reponse;
	}
	
	public static Response deleteUser(String userName) {
		Response response = given()
			.pathParam("username", userName)
		.when()
			.get(Routes.delete_url);
		
		return response;
	}

}
