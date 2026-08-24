package com.spotify.auth;

import java.io.IOException;
import java.time.Instant;
import java.util.HashMap;

import com.spotify.utils.ConfigReader;

import static io.restassured.RestAssured.*;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class TokenManager {
	
	public static String accessToken;
	
	public static Instant tokenExpiryTime;
	
	//Check Valid Access Token is available or Not
	public static String getToken() throws IOException {
		
	      if(accessToken==null || isTokenExpired()) {
	    	  generateAccessToken();
	      }
		
		
		return accessToken;
	}
	
	
	//Check Token is expired or not
	public static boolean isTokenExpired() {
		
		return Instant.now().isAfter(tokenExpiryTime);
	}
	
	
	// Generate Access Token
	public static void generateAccessToken() throws IOException {
		
		String client_id=ConfigReader.getProperty("client.id");
		String client_Secret=ConfigReader.getProperty("client.secret");
		String Refresh_token=ConfigReader.getProperty("refresh.token");
		
		
		HashMap<String,String> param=new HashMap<String,String> ();
		param.put("grant_type", "refresh_token");
		param.put("refresh_token", Refresh_token);
		param.put("client_id", client_id);
		param.put("client_secret", client_Secret);
		
		
		
		baseURI=ConfigReader.getProperty("token.url");
		
		Response resp = given()
		.header("Content-Type","application/x-www-form-urlencoded")
		.formParams(param)
		.when()
		.post("/api/token")
		.then()
		.statusCode(200)
		.extract()
		.response();
		
		JsonPath jp = resp.jsonPath();
		accessToken=jp.getString("access_token");
		int time=jp.getInt("expires_in");
		
		tokenExpiryTime=Instant.now().plusSeconds(time-300);
		
		
		
		
	}

}
