package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.Dtos.UserDto;

@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
	private RestTemplate restTemplate;
	
	@GetMapping("/{id}")
	public String placeOrder(@PathVariable Long id) {
		String url="http://USER-SERVICE/api/auth/getUser/"+id;
		UserDto user=restTemplate.getForObject(url, UserDto.class);
		return "order placed succesfully MR"+ user.getName()+"Further details will be send through an email "+ user.getEmail();
	}
}
