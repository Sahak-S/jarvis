package org.example.jarvis.controller;

import org.example.jarvis.service.JarvisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/jarvis")
@CrossOrigin(origins = "*")
public class JarvisController {
    
    private final JarvisService jarvisService;
    
    public JarvisController(JarvisService jarvisService) {
        this.jarvisService = jarvisService;
    }
    
    @PostMapping("/command")
    public ResponseEntity<Map<String, String>> processCommand(@RequestBody CommandRequest request) {
        String response = jarvisService.processCommand(request.getCommand());
        
        Map<String, String> result = Map.of(
            "command", request.getCommand(),
            "response", response
        );
        
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/system-info")
    public ResponseEntity<Map<String, Object>> getSystemInfo() {
        Map<String, Object> info = jarvisService.getSystemInfo();
        return ResponseEntity.ok(info);
    }
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> health = Map.of(
            "status", "UP",
            "service", "JARVIS",
            "message", "JARVIS is online and ready to assist"
        );
        return ResponseEntity.ok(health);
    }
    
    // Inner class for request body
    public static class CommandRequest {
        private String command;
        
        public String getCommand() {
            return command;
        }
        
        public void setCommand(String command) {
            this.command = command;
        }
    }
}
