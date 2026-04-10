package com.coding.restaurentList.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coding.restaurentList.dto.RestaurantDto;
import com.coding.restaurentList.service.RestaurantService;

@RestController
@RequestMapping("api/restaurant")
@CrossOrigin("*")
public class RestaurantController {

	private Logger logger   = LoggerFactory.getLogger(RestaurantController.class);
	@Autowired
	private RestaurantService restaurantService;

	@GetMapping("/fetchAll")
	public ResponseEntity<List<RestaurantDto>> fetchAllRestaurants() {
		logger.trace("HHHHHHH");
		return new ResponseEntity<List<RestaurantDto>>(restaurantService.fetchAll(), HttpStatus.OK);
	}
	
	
	@PostMapping("/addRestaurant")
	public ResponseEntity<String> addRestaurant(@RequestBody RestaurantDto dto) {
		restaurantService.addRestaurant(dto);
		return new ResponseEntity<String>("added", HttpStatus.CREATED);
		
	}
	
	@GetMapping("/findbyId/{id}")
	public ResponseEntity<?> findByID(@PathVariable Integer id) {
		
		return restaurantService.fetchById(id);
	}

}
