Feature: Spotify Playlist Management

Background: Given user has valid Spotify access token

@Smoke @Regression
Scenario: Create a new Spotify playlist
Given user provides a valid PlayList details
When user sends Create playlist request
Then Playlist should be created successfully
And response status code should be 201
And response shold contains Generated Playlist Id

@Regression
Scenario: Get Playlist
Given a playlist has already been created
When user requests playlist details
Then playlist information should be returned
And response status code should be 200

