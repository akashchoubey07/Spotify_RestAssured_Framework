package com.spotify.base;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import com.spotify.specifications.RequestSpecificationBuilder;

import io.restassured.response.Response;

public class BaseAPI {

    protected Response post(String endpoint, Object body) throws IOException {

        return given()
                .spec(RequestSpecificationBuilder.getRequestSpecification())
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
    }
    
    protected Response GET(String endpoint) throws IOException {
    	
    	return given()
    			.spec(RequestSpecificationBuilder.getRequestSpecification())
    			.when()
    			.get(endpoint)
    			.then()
    			.extract().response();
    }
}