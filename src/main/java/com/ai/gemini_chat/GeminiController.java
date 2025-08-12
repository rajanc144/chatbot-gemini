package com.ai.gemini_chat;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/gemini")
public class GeminiController {

    private final GeminiService geminiService;

    public GeminiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    // Load blank chat page
    @GetMapping
    public String chatPage() {
        return "chat"; // renders chat.html
    }

    // Handle form submission
    @PostMapping
    public String askGemini(@RequestParam("prompt") String prompt, Model model) {
        String response = geminiService.generateContent(prompt);
        model.addAttribute("response", response);
        return "chat"; // re-render same page with response
    }
}
