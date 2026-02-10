package com.lcwd.hotel.services.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.lcwd.hotel.entities.Hotel;
import com.lcwd.hotel.exceptions.ResourceNotFoundException;
import com.lcwd.hotel.repositories.HotelRepository;
import com.lcwd.hotel.services.HotelServices;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@Service
public class HotelServiceImpl implements HotelServices {

	private final HotelRepository hotelRepository;

	@Override
	public Hotel create(Hotel hotel) {
		
		String hotelId = UUID.randomUUID().toString();
		hotel.setHotelId(hotelId);
		return hotelRepository.save(hotel);
	}

	@Override
	public List<Hotel> getAll() {

		return hotelRepository.findAll();
	}

	@Override
	public Hotel get(String hotelId) {

		return hotelRepository.findById(hotelId).orElseThrow(()-> new ResourceNotFoundException("Hotel with given id not found"+hotelId));
	}

}
