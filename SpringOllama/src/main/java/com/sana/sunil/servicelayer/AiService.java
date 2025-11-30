package com.sana.sunil.servicelayer;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiService {

	private ChatClient ai;
	public AiService(ChatClient.Builder builder)
	{
		this.ai=builder.build();
	}
	public String getDeatils(String name)
	{
		var a="I need details of "+name+" in detail please";
		return ai.prompt(a).call().content();
	}
	
}
