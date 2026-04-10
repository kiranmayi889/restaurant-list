package com.coding.restaurentList.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.coding.restaurentList.dto.RestaurantDto;
import com.coding.restaurentList.entity.Restaurant;
import com.coding.restaurentList.mapper.RestaurantMapper;
import com.coding.restaurentList.repo.RestaurantRepository;
@Scope
@Service
public class RestaurantService {
	@Autowired
	private RestaurantRepository restaurantRepository;

	public List<RestaurantDto> fetchAll() {
		List<Restaurant> restaurantList = restaurantRepository.findAll();

		return restaurantList.stream()
				.map(restaurant -> RestaurantMapper.INSTANCE.mapRestaurantToRestaurantDto(restaurant))
				.collect(Collectors.toList());

	}

	public ResponseEntity<?> fetchById(Integer id) {
		Optional<Restaurant> restaurant = restaurantRepository.findById(id);
		if (restaurant.isPresent()) {
			return new ResponseEntity<>(RestaurantMapper.INSTANCE.mapRestaurantToRestaurantDto(restaurant.get()), HttpStatus.OK);
		} else {
			return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
		}

	}

	public void addRestaurant(RestaurantDto dto) {
		Restaurant restaurant = RestaurantMapper.INSTANCE.mapRestaurantDtoToRestaurant(dto);
		restaurantRepository.save(restaurant);

	}

}
