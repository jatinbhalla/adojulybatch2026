package com.example.website;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class App {
    static int resolvePort(String[] args) {
        String portValue = null;

        if (args != null && args.length > 0 && args[0] != null && !args[0].isBlank()) {
            portValue = args[0];
        }

        if (portValue == null || portValue.isBlank()) {
            portValue = System.getProperty("server.port");
        }

        if (portValue == null || portValue.isBlank()) {
            portValue = System.getenv("PORT");
        }

        if (portValue == null || portValue.isBlank()) {
            portValue = System.getenv("WEBSITES_PORT");
        }

        if (portValue == null || portValue.isBlank()) {
            return 8080;
        }

        try {
            return Integer.parseInt(portValue.trim());
        } catch (NumberFormatException ex) {
            return 8080;
        }
    }

    public static void main(String[] args) throws IOException {
        int port = resolvePort(args);

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", exchange -> {
            String html = """
                <!DOCTYPE html>
                <html lang=\"en\">
                <head>
                    <meta charset=\"UTF-8\">
                    <title>Java Website Sample</title>
                    <style>
                        body { font-family: Arial, sans-serif; margin: 3rem; }
                        h1 { color: #2563eb; }
                    </style>
                </head>
                <body>
                    <h1>Java Website Sample</h1>
                    <p>This page is served from a Java JAR package.</p>
                    <p>It is ready to be built by Azure Pipelines.</p>
                </body>
                </html>
                """;

            byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, bytes.length);

            try (OutputStream outputStream = exchange.getResponseBody()) {
                outputStream.write(bytes);
            }
        });

        server.setExecutor(null);
        server.start();
        System.out.println("Server started on http://localhost:" + port);
    }
}
