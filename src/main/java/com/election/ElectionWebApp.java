package com.election;

import com.election.controller.ElectionRestController;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.concurrent.Executors;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class ElectionWebApp {
    
    private static final int PORT = 8080;
    private static final ElectionRestController controller = new ElectionRestController();
    
    public static void main(String[] args) {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
            
            // Create thread pool
            server.setExecutor(Executors.newFixedThreadPool(10));
            
            // Add routes
            server.createContext("/api/district/process", new ProcessDistrictHandler());
            server.createContext("/api/districts", new GetDistrictsHandler());
            server.createContext("/api/district", new SaveDistrictHandler());
            server.createContext("/api/district/", new DistrictResultsHandler());
            
            // Start server
            server.start();
            System.out.println("🚀 Election Seat Allocation API Server started on port " + PORT);
            System.out.println("📱 Frontend should be available at http://localhost:3000");
            System.out.println("🔧 API endpoints available at http://localhost:" + PORT + "/api");
            
        } catch (IOException e) {
            System.err.println("Failed to start server: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    static class ProcessDistrictHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Enable CORS
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
            
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }
            
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendErrorResponse(exchange, 405, "Method not allowed");
                return;
            }
            
            try {
                // Read request body
                String requestBody = new String(exchange.getRequestBody().readAllBytes());
                
                // Simple JSON parsing
                Map<String, Object> request = parseJsonRequest(requestBody);
                
                // Process with controller
                Map<String, Object> response = controller.processDistrict(request);
                
                // Send response
                String jsonResponse = mapToJson(response);
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);
                
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(jsonResponse.getBytes());
                }
                
            } catch (Exception e) {
                sendErrorResponse(exchange, 400, "Bad request: " + e.getMessage());
            }
        }
        
        private Map<String, Object> parseJsonRequest(String json) {
            Map<String, Object> result = new HashMap<>();
            
            // Extract name
            Pattern namePattern = Pattern.compile("\"name\"\\s*:\\s*\"([^\"]+)\"");
            Matcher nameMatcher = namePattern.matcher(json);
            if (nameMatcher.find()) {
                result.put("name", nameMatcher.group(1));
            }
            
            // Extract totalSeats
            Pattern seatsPattern = Pattern.compile("\"totalSeats\"\\s*:\\s*(\\d+)");
            Matcher seatsMatcher = seatsPattern.matcher(json);
            if (seatsMatcher.find()) {
                result.put("totalSeats", Integer.parseInt(seatsMatcher.group(1)));
            }
            
            // Extract parties
            List<Map<String, Object>> parties = new ArrayList<>();
            Pattern partiesPattern = Pattern.compile("\"parties\"\\s*:\\s*\\[(.*?)\\]", Pattern.DOTALL);
            Matcher partiesMatcher = partiesPattern.matcher(json);
            if (partiesMatcher.find()) {
                String partiesStr = partiesMatcher.group(1);
                Pattern partyPattern = Pattern.compile("\\{[^}]*\"name\"\\s*:\\s*\"([^\"]+)\"[^}]*\"voteCount\"\\s*:\\s*(\\d+)[^}]*\\}");
                Matcher partyMatcher = partyPattern.matcher(partiesStr);
                while (partyMatcher.find()) {
                    Map<String, Object> party = new HashMap<>();
                    party.put("name", partyMatcher.group(1));
                    party.put("voteCount", Integer.parseInt(partyMatcher.group(2)));
                    parties.add(party);
                }
            }
            result.put("parties", parties);
            
            return result;
        }
    }
    
    static class GetDistrictsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
            
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }
            
            List<Map<String, Object>> districts = new ArrayList<>();
            String jsonResponse = listToJson(districts);
            
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);
            
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(jsonResponse.getBytes());
            }
        }
    }
    
    static class SaveDistrictHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
            
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }
            
            Map<String, Object> response = new HashMap<>();
            response.put("id", "1");
            response.put("message", "District saved successfully");
            
            String jsonResponse = mapToJson(response);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);
            
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(jsonResponse.getBytes());
            }
        }
    }
    
    static class DistrictResultsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
            
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }
            
            sendErrorResponse(exchange, 404, "District not found");
        }
    }
    
    private static void sendErrorResponse(HttpExchange exchange, int code, String message) throws IOException {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("error", message);
        
        String jsonResponse = mapToJson(errorResponse);
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(code, jsonResponse.getBytes().length);
        
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(jsonResponse.getBytes());
        }
    }
    
    private static String mapToJson(Map<String, Object> map) {
        StringBuilder json = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!first) json.append(",");
            json.append("\"").append(entry.getKey()).append("\":");
            
            Object value = entry.getValue();
            if (value instanceof String) {
                json.append("\"").append(value).append("\"");
            } else if (value instanceof List) {
                json.append(listToJson((List<?>) value));
            } else {
                json.append(value);
            }
            first = false;
        }
        json.append("}");
        return json.toString();
    }
    
    private static String listToJson(List<?> list) {
        StringBuilder json = new StringBuilder("[");
        boolean first = true;
        for (Object item : list) {
            if (!first) json.append(",");
            if (item instanceof Map) {
                json.append(mapToJson((Map<String, Object>) item));
            } else {
                json.append(item);
            }
            first = false;
        }
        json.append("]");
        return json.toString();
    }
} 