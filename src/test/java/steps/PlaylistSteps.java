package steps;

import java.io.IOException;

import org.testng.Assert;

import com.spotify.api.PlaylistAPI;
import com.spotify.pojo.playlist.PlaylistRequest;

import context.SenariosContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class PlaylistSteps {
	
	PlaylistRequest requestCreate;
	PlaylistAPI playlistAPI;
	 Response response;
	 //String playlistId;
	 
	 SenariosContext scenarioContext = new SenariosContext();
	 
	 public PlaylistSteps() {
	        playlistAPI = new PlaylistAPI();
	    }
	
	@Given("user provides a valid PlayList details")
	public void user_provides_a_valid_play_list_details() {
		
		requestCreate=new PlaylistRequest();
		requestCreate.setName("RockPlaylist Test 0011");
		requestCreate.setDescription("This is Rockplaylist Test Creation");
		requestCreate.setPublic(false);
	    
	}
	@When("user sends Create playlist request")
	public void user_sends_create_playlist_request() throws IOException {
		
		

         response = playlistAPI.createPlaylist(requestCreate);
	    
	}
	@Then("Playlist should be created successfully")
	public void playlist_should_be_created_successfully() {
		Assert.assertNotNull(response);
        Assert.assertNotNull(
                response.jsonPath().getString("id")
        );
	}
	
	@Then("response status code should be {int}")
	public void response_status_code_should_be(Integer int1) {
		Assert.assertEquals(
                response.getStatusCode(),
                int1.intValue()
        );
	}
	
	@Then("response shold contains Generated Playlist Id")
	public void response_shold_contains_generated_playlist_id() {
		String  playlistId = response.jsonPath().getString("id");

	        Assert.assertNotNull(playlistId);
	        Assert.assertFalse(playlistId.isEmpty());
	        
	        scenarioContext.setPlaylistId(playlistId);

	        System.out.println(
	                "Generated Playlist ID: " + playlistId);
	}
	
	
	
	//------------------------------------------------------------
	
	@Given("a playlist has already been created")
	public void a_playlist_has_already_been_created() {
	    
	}
	@When("user requests playlist details")
	public void user_requests_playlist_details() throws IOException {
		String playlistID=scenarioContext.getPlaylistId();
		response = playlistAPI.getPlaylist(playlistID);
		
	}
	@Then("playlist information should be returned")
	public void playlist_information_should_be_returned() {
		Assert.assertNotNull(response);

	    Assert.assertNotNull(
	        response.jsonPath().getString("id")
	    );

	    Assert.assertNotNull(
	        response.jsonPath().getString("name")
	    );
	    
	    
	}
	

}
