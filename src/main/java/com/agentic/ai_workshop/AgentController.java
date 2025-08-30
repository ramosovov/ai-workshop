package com.agentic.ai_workshop; 

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AgentController {

    @GetMapping("/chat")
    public String chat(@RequestParam String prompt) {
        return "You said: " + prompt;
    }
}
