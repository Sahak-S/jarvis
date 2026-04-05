package org.example.jarvis.service;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class JarvisService {
    
    private final CommandProcessor commandProcessor;
    
    public JarvisService(CommandProcessor commandProcessor) {
        this.commandProcessor = commandProcessor;
    }
    
    public String processCommand(String command) {
        if (command == null || command.trim().isEmpty()) {
            return "I didn't hear anything. Please try again.";
        }
        
        String lowerCommand = command.toLowerCase().trim();
        
        // Greeting commands
        if (lowerCommand.contains("hello") || lowerCommand.contains("hi jarvis") || lowerCommand.contains("hey jarvis")) {
            return "Hello! I'm JARVIS, your personal assistant. How can I help you today?";
        }
        
        // Time commands
        if (lowerCommand.contains("time") || lowerCommand.contains("what time")) {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            return "The current time is " + now.format(formatter);
        }
        
        // Date commands
        if (lowerCommand.contains("date") || lowerCommand.contains("what day")) {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy");
            return "Today is " + now.format(formatter);
        }
        
        // Status check
        if (lowerCommand.contains("status") || lowerCommand.contains("system status")) {
            return "All systems are operational. JARVIS is online and ready to assist.";
        }
        
        // Help command
        if (lowerCommand.contains("help") || lowerCommand.contains("what can you do")) {
            return getHelpMessage();
        }
        
        // Thank you
        if (lowerCommand.contains("thank") || lowerCommand.contains("thanks")) {
            return "You're welcome! Is there anything else I can help you with?";
        }
        
        // Goodbye
        if (lowerCommand.contains("goodbye") || lowerCommand.contains("bye") || lowerCommand.contains("see you")) {
            return "Goodbye! Have a great day. I'll be here when you need me.";
        }
        
        // Process custom commands
        String customResponse = commandProcessor.processCommand(lowerCommand);
        if (customResponse != null) {
            return customResponse;
        }
        
        // Default response
        return "I'm not sure how to help with that. You can ask me about the time, date, system status, or type 'help' to see what I can do.";
    }
    
    private String getHelpMessage() {
        return "I can help you with:\n" +
               "- Time and date inquiries\n" +
               "- System status checks\n" +
               "- Basic commands and information\n" +
               "- Custom commands (configure in CommandProcessor)\n" +
               "\nJust ask me anything!";
    }
    
    public Map<String, Object> getSystemInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("name", "JARVIS");
        info.put("version", "1.0.0");
        info.put("status", "online");
        info.put("timestamp", LocalDateTime.now().toString());
        info.put("availableCommands", Arrays.asList(
            "hello/hi - Greet JARVIS",
            "time - Get current time",
            "date - Get current date",
            "status - Check system status",
            "help - Show available commands",
            "goodbye/bye - Say goodbye"
        ));
        return info;
    }
}
