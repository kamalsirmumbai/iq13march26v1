package com.kamalsir.InspirationalQuote;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;
import tools.jackson.databind.JsonNode;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class InspirationalQuoteService {

	@Autowired
	ObjectMapper objectMapper;

	@Autowired
	RestTemplate restTemplate;

	public ObjectNode giq() 
	{
//		ObjectMapper objectMapper = new ObjectMapper();
		try {
			// Spring --> API
			String url = "https://quotes-api-self.vercel.app/quote";
//			RestTemplate restTemplate = new RestTemplate();
			String response = restTemplate.getForObject(url, String.class);
			JsonNode jsondata =  objectMapper.readTree(response);

			// Spring --> FE
			ObjectNode data = objectMapper.createObjectNode();
			data.put("status", "success");
			data.put("quote",  jsondata.get("quote").asText());
			data.put("author", jsondata.get("author").asText());
			return data;
		} catch(Exception e ) {
			ObjectNode err = objectMapper.createObjectNode();
			err.put("status", "failed");
			err.put("errmsg",  e.getMessage());
			return err;
		}

	}
}








