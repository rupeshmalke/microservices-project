package com.icwd.rating.services;

import java.util.List;

import com.icwd.rating.entities.Rating;

public interface RatingService {

	//create

	public Rating createRating(Rating rating);

	//get all ratings

	List<Rating> getAllRatings();

	//get all ratings by userId

	List<Rating> getRatingsByUserId(String userId);

	//get all ratings by hotelId
	List<Rating> getRatingsByHotelId(String hotelId);


}
