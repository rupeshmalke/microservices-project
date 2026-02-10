package com.lcwd.user.service.services.impl;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.lcwd.user.service.entities.Hotel;
import com.lcwd.user.service.entities.Rating;
import com.lcwd.user.service.entities.User;
import com.lcwd.user.service.exception.ResourceNotFoundException;
import com.lcwd.user.service.external.services.HotelService;
import com.lcwd.user.service.repositories.UserRepository;
import com.lcwd.user.service.services.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;

	private final RestTemplate restTemplate;
	
	private final HotelService hotelService;

	private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

	@Override
	public User saveUser(User user) {
		// generate unique user id
		String randomUserId = UUID.randomUUID().toString();
		user.setUserId(randomUserId);
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {
		// implement rating service call with the help of rest template


		return userRepository.findAll();
	}

	@Override
	public User getUser(String userId) {
		// get user from database with the help of user repository
		User user =	 userRepository.findById(userId).orElseThrow(()->
		new ResourceNotFoundException("User with given id not found:"+userId));
		// fetch rating of the above user from RATING-SERVICE
		// http://localhost:8083/ratings/users/20136ee3-84df-40bc-a38c-a9ad5f321a82


		Rating[] ratingsOfUser = restTemplate.getForObject( "http://RatingService/ratings/users/" + user.getUserId(), Rating[].class);
		log.info("Ratings of user: {}", Arrays.toString(ratingsOfUser));

		List<Rating> ratings = Arrays.stream(ratingsOfUser).toList();

		List<Rating> ratingList = ratings.stream().map(rating->{

			//api call to hotel service to get the hotel details
			//http://localhost:8082/hotels/03ad29b2-8ff1-43e2-b062-e740c0308e60

	/*		ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://HotelService/hotels/" + rating.getHotelId(),
					Hotel.class);
			
			
			Hotel hotel = forEntity.getBody();
			log.info("Response status code: {}", forEntity.getStatusCode());
*/
			
			Hotel hotel = hotelService.getHotel(rating.getHotelId());
			
			// set hotel to rating
			rating.setHotel(hotel);


			// return the rating

			return rating;

		}).collect(Collectors.toList());

		user.setRatings(ratingList);

		return user;


	}




}
