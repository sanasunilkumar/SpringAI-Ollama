package com.sana.sunil.controllayer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sana.sunil.servicelayer.AiService;

@RestController
public class HomeController {

	@Autowired
	private AiService a;

	public AiService getA() {
		return a;
	}

	public void setA(AiService a) {
		this.a = a;
	}
	
	
	@PostMapping("/home")
	public String getName(@RequestBody String name)
	{
		return a.getDeatils(name);
	}
	
}
