package com.spotify.specifications;

import java.io.IOException;

import com.spotify.auth.TokenManager;
import com.spotify.utils.ConfigReader;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecificationBuilder {
	
	public static RequestSpecification getRequestSpecification() throws IOException {

	    return new RequestSpecBuilder()
	            .setBaseUri(ConfigReader.getProperty("base.url"))
	            .setBasePath(ConfigReader.getProperty("base.path"))
	            
	            .addHeader("Authorization", "Bearer "+TokenManager.getToken())
	            .setContentType(ContentType.JSON)
	            
	            .build();
	}

}
