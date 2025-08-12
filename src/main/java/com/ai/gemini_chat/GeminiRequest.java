package com.ai.gemini_chat;

import java.util.List;
import java.util.Map;

    public class GeminiRequest {
        private List<Map<String, List<Map<String, String>>>> contents;

        public GeminiRequest(String prompt) {
            this.contents = List.of(
                    Map.of("parts", List.of(Map.of("text", prompt)))
            );
        }

        public List<Map<String, List<Map<String, String>>>> getContents() {
            return contents;
        }

        public void setContents(List<Map<String, List<Map<String, String>>>> contents) {
            this.contents = contents;
        }
    }


