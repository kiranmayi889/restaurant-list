package com.coding.restaurentList.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.coding.restaurentList.dto.RestaurantDto;
import com.coding.restaurentList.entity.Restaurant;

@Mapper
public interface RestaurantMapper {
	RestaurantMapper INSTANCE = Mappers.getMapper(RestaurantMapper.class);

	public Restaurant mapRestaurantDtoToRestaurant(RestaurantDto dto);

	public RestaurantDto mapRestaurantToRestaurantDto(Restaurant resta);

}
