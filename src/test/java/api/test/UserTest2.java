package api.test;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.endpoints.UserEndpoints2;
import api.payload.User;
import io.restassured.response.Response;

public class UserTest2 {

	
	Faker faker;
	
	User userPayload;
	
	public Logger logger;
	
	@BeforeClass 
	public void setupData() 
	{
		faker= new Faker();
		userPayload=new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPasword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		
		//logs
		logger= LogManager.getLogger(this.getClass());
	
	}
	
	@Test(priority=1)
	public void testPostUser() 
	{
			
		logger.info("*************Creating User*****************");
		
		Response response = UserEndpoints2.createUser(userPayload);
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("*********User is Created*********************");
	}
	
	@Test(priority=2)
	public void testGetUserbyName()
	{
		logger.info("**************Reading User Info******************");
		
		Response response = UserEndpoints2.readUser(this.userPayload.getUsername());               //from payload will call the method to use username
		response.then().log().all();
		
		//response.statusCode(); can also be use
	    Assert.assertEquals(response.getStatusCode(),200);
	    
	    logger.info("******************User Info is displayed*********************");
	    
	}
	
	@Test(priority=3)
	public void testUpdateUserbyName()
	{
		logger.info("*************Updating User*****************");
		//update data using payload
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		
		
	    Response response = UserEndpoints2.updateUser(this.userPayload.getUsername(), userPayload);       //if we want to use same username then use this keyword
		//response.then().log().all();
		//another method to validate response
		response.then().log().body().statusCode(200);            //rest assured assertion both are same
		
		Assert.assertEquals(response.getStatusCode(), 200);        //testng assertion
		
		logger.info("************* User Updated*****************");
		//Checking data after update
		Response responseAfterUpdate = UserEndpoints2.readUser(this.userPayload.getUsername());              
	    Assert.assertEquals(responseAfterUpdate.getStatusCode(),200);
		
	}
	
	
	@Test(priority=4)
	public void testDeleteUserbyName()
	{
	
		logger.info("*************Deleting User*****************");
		//extracting data using same username using 'this'keywrod
		Response response=UserEndpoints2.deleteUser(this.userPayload.getUsername());    //this wil pass the username in delete req, can access current payload using 'this'
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("************* Use Deletedr*****************");
		
		
	}
	
	
	
	
	
	
	
	
}
