package com.kamalsir.InspirationalQuote;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import tools.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@CrossOrigin(origins="*")
public class InspirationalQuoteController {

	@Autowired
	InspirationalQuoteService service;

	@GetMapping("/giq")
	public ObjectNode giq() 
	{
		return service.giq();
	}
}








