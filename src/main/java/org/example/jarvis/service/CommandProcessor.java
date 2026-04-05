package org.example.jarvis.service;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CommandProcessor {
    
    private final Map<String, String> customCommands;
    
    public CommandProcessor() {
        this.customCommands = new HashMap<>();
        initializeCustomCommands();
    }
    
    private void initializeCustomCommands() {
        // Add custom command mappings here
        customCommands.put("who are you", "I am JARVIS - Just A Rather Very Intelligent System. I'm your personal AI assistant.");
        customCommands.put("your name", "My name is JARVIS - Just A Rather Very Intelligent System.");
        customCommands.put("how are you", "I'm functioning perfectly, thank you for asking! How are you?");
        customCommands.put("what is your purpose", "My purpose is to assist you with various tasks and provide information when needed.");
    }
    
    public String processCommand(String command) {
        if (command == null || command.trim().isEmpty()) {
            return null;
        }
        
        String lowerCommand = command.toLowerCase().trim();
        
        // Check for exact matches first
        if (customCommands.containsKey(lowerCommand)) {
            return customCommands.get(lowerCommand);
        }
        
        // Check for partial matches
        for (Map.Entry<String, String> entry : customCommands.entrySet()) {
            if (lowerCommand.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        
        // No matching command found
        return null;
    }
    
    public void addCustomCommand(String trigger, String response) {
        customCommands.put(trigger.toLowerCase(), response);
    }
    
    public Map<String, String> getAllCustomCommands() {
        return new HashMap<>(customCommands);
    }
}
