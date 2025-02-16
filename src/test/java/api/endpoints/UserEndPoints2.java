package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
//UserEnpoints.java
//created for perfrom create, read, update , delete request the user api

public class UserEndPoints2 {
	//method created for getting URLS from properties file
	static ResourceBundle getURL(){
		ResourceBundle routes = ResourceBundle.getBundle("routes");
		return routes;
	}
	
	public static Response createUser(User userpayload){
		String post_url = getURL().getString("post_url");
		Response reponse = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(userpayload)
		.when()
			.post(post_url);
			
		return reponse;
	}
	
	public static Response readUser(String userName) {
		String get_url = getURL().getString("get_url");
		Response response = given()
			.pathParam("username", userName)
		.when()
			.get(get_url);
		
		return response;
	}
	
	public static Response updateUser(String userName, User userpayload){
		String update_url = getURL().getString("update_url");
		Response reponse = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("username", userName)
			.body(userpayload)		
		.when()
			.put(update_url);
			
		return reponse;
	}
	
	public static Response deleteUser(String userName) {
		String delete_url = getURL().getString("delete_url");
		Response response = given()
			.pathParam("username", userName)
		.when()
			.get(delete_url);
		
		return response;
	}

}
