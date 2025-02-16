package api.test;


import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2;
import api.payload.User;
import io.restassured.response.Response;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UserTest {
	
	Faker faker;
	User userpayload;
	public Logger logger;
	@BeforeClass
	public void setup() {
		faker = new Faker();
		userpayload = new User();
		
		userpayload.setId(faker.idNumber().hashCode());
		userpayload.setUsername(faker.name().username());
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		userpayload.setPassword(faker.internet().password(5,10));
		userpayload.setPhone(faker.phoneNumber().cellPhone());
		
		//logs
		logger = LogManager.getLogger(this.getClass());
		logger.debug("debugging........");
		
	}
	
	@Test(priority=1)
	public void testPostUser() {
		logger.info("********** Creating user ********");
		Response reponse = UserEndPoints2.createUser(userpayload);
		reponse.then().log().all();
		
		Assert.assertEquals(reponse.getStatusCode(),200);
		logger.info("********** user is created ********");
		
	}
	
	@Test(priority=2)
	public void testGetUserByName() {
		logger.info("********** Reading user info ********");
		Response response = UserEndPoints2.readUser(this.userpayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
		logger.info("********** user info is dispalyed ********");
	}
	
	@Test(priority=3)
	public void testUpdateUserByName() {
		logger.info("********** Updating user ********");
		//update the existing record
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		
		Response reponse = UserEndPoints2.updateUser(this.userpayload.getUsername(),userpayload);
		reponse.then().log().all();
		reponse.then().log().body();
		
		Assert.assertEquals(reponse.getStatusCode(),200);
		logger.info("********** user updated ********");
		
		//Checking data after update
		Response responseAfteUpdate = UserEndPoints2.readUser(this.userpayload.getUsername());
		responseAfteUpdate.then().log().all();
		Assert.assertEquals(responseAfteUpdate.getStatusCode(),200);
		
		
	}
	
	@Test(priority=4)
	public void testDeletByUserByName() {
		logger.info("********** Deleting user ********");
		Response reponse = UserEndPoints2.deleteUser(this.userpayload.getUsername());
		Assert.assertEquals(reponse.getStatusCode(), 200);
		logger.info("********** Deleted user ********");
	}
	
}
