package com.icwd.rating.services.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.icwd.rating.entities.Rating;
import com.icwd.rating.repository.RatingRepository;
import com.icwd.rating.services.RatingService;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor

public class RatingServiceImpl implements RatingService {

	private final RatingRepository ratingRepository;

	@Override
	public Rating createRating(Rating rating) {

		//generate unique rating id
		String ratingId = UUID.randomUUID().toString();
		rating.setRatingId(ratingId);
		return ratingRepository.save(rating);
	}

	@Override
	public List<Rating> getAllRatings() {

		return ratingRepository.findAll();
	}

	@Override
	public List<Rating> getRatingsByUserId(String userId) {

		return ratingRepository.findByUserId(userId);
	}

	@Override
	public List<Rating> getRatingsByHotelId(String hotelId) {

		return ratingRepository.findByHotelId(hotelId);
	}

}
