package com.spotify.api;

import java.io.IOException;

import com.spotify.base.BaseAPI;
import com.spotify.constants.EndPoints;
import com.spotify.pojo.playlist.PlaylistRequest;

import io.restassured.response.Response;

public class PlaylistAPI extends BaseAPI{
	
	
	public Response createPlaylist(PlaylistRequest request) throws IOException {
		/*
		Response resp = given()
		.spec(RequestSpecificationBuilder.getRequestSpecification())
		.body(request)
		.when()
		.post(EndPoints.CREATE_PLAYLIST)
		.then()
		.extract().response();
		
		return resp;
		*/
		
		Response resp = post(
				EndPoints.CREATE_PLAYLIST, request
				);
		
		return resp;
		
		
	}
	
	
	public Response getPlaylist(String playlistID) throws IOException {
		
		Response resp = GET(EndPoints.GET_PLAYLIST.replace("{playlist_id}", playlistID));
		
		return resp;
	}
	
	

}
